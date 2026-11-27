package DAO;

import Config.KoneksiJDBC;
import model.transaksi;
import java.sql.*;
import java.util.ArrayList;

public class transaksiDAO {

    private Connection getConnection() throws SQLException {
        if (KoneksiJDBC.con == null || KoneksiJDBC.con.isClosed()) {
            new KoneksiJDBC().config();
        }
        return KoneksiJDBC.con;
    }

    // CREATE
    public boolean tambah(transaksi t) {
        String sql = "INSERT INTO Transaksi "
                + "(idPelanggan, Tanggal, Total, "
                + "`Status Pembayaran`, `Status Pengerjaan`, "
                + "Catatan, `Nomor Polisi Mobil`) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, t.getIdPelanggan());
            ps.setTimestamp(2, t.getTanggal());
            ps.setDouble(3, t.getTotal());
            ps.setString(4, t.getStatusPembayaran());
            ps.setString(5, t.getStatusPengerjaan());
            ps.setString(6, t.getCatatan());
            ps.setString(7, t.getNomorPolisiMobil());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // READ
    public ArrayList<transaksi> getAll() {
        ArrayList<transaksi> data = new ArrayList<>();
        String sql = "SELECT * FROM Transaksi";

        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                transaksi t = new transaksi();

                t.setIdTransaksi(rs.getInt("idTransaksi"));
                t.setIdPelanggan(rs.getInt("idPelanggan"));
                t.setTanggal(rs.getTimestamp("Tanggal"));
                t.setTotal(rs.getDouble("Total"));
                t.setStatusPembayaran(rs.getString("Status Pembayaran"));
                t.setStatusPengerjaan(rs.getString("Status Pengerjaan"));
                t.setCatatan(rs.getString("Catatan"));
                t.setNomorPolisiMobil(rs.getString("Nomor Polisi Mobil"));

                data.add(t);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    // UPDATE
    public boolean update(transaksi t) {
        String sql = "UPDATE Transaksi SET "
                + "idPelanggan=?, Tanggal=?, Total=?, "
                + "`Status Pembayaran`=?, `Status Pengerjaan`=?, "
                + "Catatan=?, `Nomor Polisi Mobil`=? "
                + "WHERE idTransaksi=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, t.getIdPelanggan());
            ps.setTimestamp(2, t.getTanggal());
            ps.setDouble(3, t.getTotal());
            ps.setString(4, t.getStatusPembayaran());
            ps.setString(5, t.getStatusPengerjaan());
            ps.setString(6, t.getCatatan());
            ps.setString(7, t.getNomorPolisiMobil());
            ps.setInt(8, t.getIdTransaksi());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean hapus(int id) {
        String sql = "DELETE FROM Transaksi WHERE idTransaksi=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
