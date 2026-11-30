
package DAO;

import Config.KoneksiJDBC;
import model.layanan;
import java.sql.*;
import java.util.ArrayList;


public class layananDAO {

    private Connection getConnection() throws SQLException {
        if (KoneksiJDBC.con == null || KoneksiJDBC.con.isClosed()) {
            new KoneksiJDBC().config();
        }
        return KoneksiJDBC.con;
    }

    // CREATE
    public boolean tambah(layanan p) {
        String sql = "INSERT INTO `Paket Layanan` "
                + "(`Nama Paket Layanan`, Estimasi, Deskripsi, Harga) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getNamaPaketLayanan());
            ps.setInt(2, p.getEstimasi());
            ps.setString(3, p.getDeskripsi());
            ps.setDouble(4, p.getHarga());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // READ
    public ArrayList<layanan> getAll() {
        ArrayList<layanan> data = new ArrayList<>();
        String sql = "SELECT * FROM `Paket Layanan`";

        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                layanan p = new layanan();

                p.setIdPktLyn(rs.getInt("idPktLyn"));
                p.setNamaPaketLayanan(rs.getString("Nama Paket Layanan"));
                p.setEstimasi(rs.getInt("Estimasi"));
                p.setDeskripsi(rs.getString("Deskripsi"));
                p.setHarga(rs.getDouble("Harga"));

                data.add(p);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    // READ - berdasarkan id
    public layanan getById(int id) {
        String sql = "SELECT * FROM `Paket Layanan` WHERE idPktLyn=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    layanan p = new layanan();
                    p.setIdPktLyn(rs.getInt("idPktLyn"));
                    p.setNamaPaketLayanan(rs.getString("Nama Paket Layanan"));
                    p.setEstimasi(rs.getInt("Estimasi"));
                    p.setDeskripsi(rs.getString("Deskripsi"));
                    p.setHarga(rs.getDouble("Harga"));
                    return p;
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // UPDATE
    public boolean update(layanan p) {
        String sql = "UPDATE `Paket Layanan` SET "
                + "`Nama Paket Layanan`=?, Estimasi=?, Deskripsi=?, Harga=? "
                + "WHERE idPktLyn=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getNamaPaketLayanan());
            ps.setInt(2, p.getEstimasi());
            ps.setString(3, p.getDeskripsi());
            ps.setDouble(4, p.getHarga());
            ps.setInt(5, p.getIdPktLyn());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean hapus(int id) {
        String sql = "DELETE FROM `Paket Layanan` WHERE idPktLyn=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    
    public ArrayList<Object[]> getLayananTerlaris(int limit) {
        ArrayList<Object[]> data = new ArrayList<>();
        String sql = "SELECT pl.idPktLyn, pl.`Nama Paket Layanan`, "
                + "SUM(dt.`Jumlah Paket`) AS total_terjual, "
                + "SUM(dt.Subtotal) AS total_pendapatan "
                + "FROM `Detail Transaksi` dt "
                + "JOIN `Paket Layanan` pl ON dt.idPktLyn = pl.idPktLyn "
                + "GROUP BY pl.idPktLyn, pl.`Nama Paket Layanan` "
                + "ORDER BY total_terjual DESC, total_pendapatan DESC "
                + "LIMIT ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    data.add(new Object[]{
                        rs.getInt("idPktLyn"),
                        rs.getString("Nama Paket Layanan"),
                        rs.getInt("total_terjual"),
                        rs.getDouble("total_pendapatan")
                    });
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    // READ - layanan terlaris pada rentang tanggal tertentu
    public ArrayList<Object[]> getLayananTerlaris(int limit, Timestamp awal, Timestamp akhir) {
        ArrayList<Object[]> data = new ArrayList<>();
        String sql = "SELECT pl.idPktLyn, pl.`Nama Paket Layanan`, "
                + "SUM(dt.`Jumlah Paket`) AS total_terjual, "
                + "SUM(dt.Subtotal) AS total_pendapatan "
                + "FROM `Detail Transaksi` dt "
                + "JOIN `Paket Layanan` pl ON dt.idPktLyn = pl.idPktLyn "
                + "JOIN Transaksi t ON dt.idTransaksi = t.idTransaksi "
                + "WHERE t.Tanggal >= ? AND t.Tanggal < ? "
                + "GROUP BY pl.idPktLyn, pl.`Nama Paket Layanan` "
                + "ORDER BY total_terjual DESC, total_pendapatan DESC "
                + "LIMIT ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setTimestamp(1, awal);
            ps.setTimestamp(2, akhir);
            ps.setInt(3, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    data.add(new Object[]{
                        rs.getInt("idPktLyn"),
                        rs.getString("Nama Paket Layanan"),
                        rs.getInt("total_terjual"),
                        rs.getDouble("total_pendapatan")
                    });
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    public Object[] getLayananTerlarisSatu() {
        ArrayList<Object[]> hasil = getLayananTerlaris(1);
        return hasil.isEmpty() ? null : hasil.get(0);
    }
}
