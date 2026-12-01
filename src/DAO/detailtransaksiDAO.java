
package DAO;

import Config.KoneksiJDBC;
import model.detailtransaksi;
import java.sql.*;
import java.util.ArrayList;

public class detailtransaksiDAO {

    private Connection getConnection() throws SQLException {
        if (KoneksiJDBC.con == null || KoneksiJDBC.con.isClosed()) {
            new KoneksiJDBC().config();
        }
        return KoneksiJDBC.con;
    }

    // CREATE
    public boolean tambah(detailtransaksi d) {
        String sql = "INSERT INTO `Detail Transaksi` "
                + "(idTransaksi, idPktLyn, `Nama Paket`, "
                + "`Jumlah Paket`, Subtotal) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, d.getIdTransaksi());
            ps.setInt(2, d.getIdPktLyn());
            ps.setString(3, d.getNamaPaket());
            ps.setInt(4, d.getJumlahPaket());
            ps.setDouble(5, d.getSubtotal());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // READ
    public ArrayList<detailtransaksi> getAll() {
        ArrayList<detailtransaksi> data = new ArrayList<>();
        String sql = "SELECT * FROM `Detail Transaksi`";

        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                detailtransaksi d = new detailtransaksi();

                d.setIdDetailTR(rs.getInt("idDetailTR"));
                d.setIdTransaksi(rs.getInt("idTransaksi"));
                d.setIdPktLyn(rs.getInt("idPktLyn"));
                d.setNamaPaket(rs.getString("Nama Paket"));
                d.setJumlahPaket(rs.getInt("Jumlah Paket"));
                d.setSubtotal(rs.getDouble("Subtotal"));

                data.add(d);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    // READ - detail berdasarkan id transaksi
    public ArrayList<detailtransaksi> getByTransaksi(int idTransaksi) {
        ArrayList<detailtransaksi> data = new ArrayList<>();
        String sql = "SELECT * FROM `Detail Transaksi` WHERE idTransaksi=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, idTransaksi);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    detailtransaksi d = new detailtransaksi();
                    d.setIdDetailTR(rs.getInt("idDetailTR"));
                    d.setIdTransaksi(rs.getInt("idTransaksi"));
                    d.setIdPktLyn(rs.getInt("idPktLyn"));
                    d.setNamaPaket(rs.getString("Nama Paket"));
                    d.setJumlahPaket(rs.getInt("Jumlah Paket"));
                    d.setSubtotal(rs.getDouble("Subtotal"));
                    data.add(d);
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    // UPDATE
//    public boolean update(detailtransaksi d) {
//        String sql = "UPDATE `Detail Transaksi` SET "
//                + "idTransaksi=?, idPktLyn=?, `Nama Paket`=?, "
//                + "`Jumlah Paket`=?, Subtotal=? "
//                + "WHERE idDetailTR=?";
//
//        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
//            ps.setInt(1, d.getIdTransaksi());
//            ps.setInt(2, d.getIdPktLyn());
//            ps.setString(3, d.getNamaPaket());
//            ps.setInt(4, d.getJumlahPaket());
//            ps.setDouble(5, d.getSubtotal());
//            ps.setInt(6, d.getIdDetailTR());
//
//            return ps.executeUpdate() > 0;
//        } catch (SQLException e) {
//            System.out.println(e.getMessage());
//            return false;
//        }
//    }

    // DELETE
    public boolean hapus(int id) {
        String sql = "DELETE FROM `Detail Transaksi` WHERE idDetailTR=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
