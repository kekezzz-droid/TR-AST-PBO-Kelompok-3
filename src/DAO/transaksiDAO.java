package DAO;

import Config.KoneksiJDBC;
import model.detailtransaksi;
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
        return tambahDanKembalikanId(t) > 0;
    }

    // CREATE - mengembalikan id transaksi yang baru dibuat
    public int tambahDanKembalikanId(transaksi t) {
        String sql = "INSERT INTO Transaksi "
                + "(idPelanggan, Tanggal, Total, "
                + "`Status Pembayaran`, `Status Pengerjaan`, "
                + "Catatan, `Nomor Polisi Mobil`) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, t.getIdPelanggan());
            ps.setTimestamp(2, t.getTanggal());
            ps.setDouble(3, t.getTotal());
            ps.setString(4, t.getStatusPembayaran());
            ps.setString(5, t.getStatusPengerjaan());
            ps.setString(6, t.getCatatan());
            ps.setString(7, t.getNomorPolisiMobil());

            if (ps.executeUpdate() == 0) {
                return -1;
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
            return -1;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return -1;
        }
    }

    // CREATE - menyimpan transaksi beserta detailnya dalam satu transaksi database
    public int simpanTransaksi(transaksi t, ArrayList<detailtransaksi> detail) {
        String sqlTransaksi = "INSERT INTO Transaksi "
                + "(idPelanggan, Tanggal, Total, "
                + "`Status Pembayaran`, `Status Pengerjaan`, "
                + "Catatan, `Nomor Polisi Mobil`) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlDetail = "INSERT INTO `Detail Transaksi` "
                + "(idTransaksi, idPktLyn, `Nama Paket`, `Jumlah Paket`, Subtotal) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = getConnection();
            boolean autoCommit = con.getAutoCommit();
            con.setAutoCommit(false);

            try {
                int idTransaksi;

                try (PreparedStatement ps = con.prepareStatement(sqlTransaksi, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, t.getIdPelanggan());
                    ps.setTimestamp(2, t.getTanggal());
                    ps.setDouble(3, t.getTotal());
                    ps.setString(4, t.getStatusPembayaran());
                    ps.setString(5, t.getStatusPengerjaan());
                    ps.setString(6, t.getCatatan());
                    ps.setString(7, t.getNomorPolisiMobil());

                    if (ps.executeUpdate() == 0) {
                        con.rollback();
                        return -1;
                    }

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            con.rollback();
                            return -1;
                        }
                        idTransaksi = keys.getInt(1);
                    }
                }

                if (detail != null && !detail.isEmpty()) {
                    try (PreparedStatement psd = con.prepareStatement(sqlDetail)) {
                        for (detailtransaksi d : detail) {
                            psd.setInt(1, idTransaksi);
                            psd.setInt(2, d.getIdPktLyn());
                            psd.setString(3, d.getNamaPaket());
                            psd.setInt(4, d.getJumlahPaket());
                            psd.setDouble(5, d.getSubtotal());
                            psd.addBatch();
                        }
                        psd.executeBatch();
                    }
                }

                con.commit();
                return idTransaksi;
            } catch (SQLException e) {
                con.rollback();
                System.out.println(e.getMessage());
                return -1;
            } finally {
                con.setAutoCommit(autoCommit);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return -1;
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

    // READ - riwayat transaksi lengkap dengan nama pelanggan dan jumlah layanan
    public ArrayList<Object[]> getAllRiwayat() {
        ArrayList<Object[]> data = new ArrayList<>();
        String sql = "SELECT t.idTransaksi, t.Tanggal, "
                + "COALESCE(p.Nama, '-') AS NamaPelanggan, "
                + "COALESCE(t.`Nomor Polisi Mobil`, '-') AS NomorPolisi, "
                + "COALESCE(SUM(dt.`Jumlah Paket`), 0) AS TotalLayanan, "
                + "t.Total "
                + "FROM Transaksi t "
                + "LEFT JOIN Pelanggan p ON t.idPelanggan = p.idPelanggan "
                + "LEFT JOIN `Detail Transaksi` dt ON t.idTransaksi = dt.idTransaksi "
                + "GROUP BY t.idTransaksi, t.Tanggal, p.Nama, t.`Nomor Polisi Mobil`, t.Total "
                + "ORDER BY t.Tanggal DESC, t.idTransaksi DESC";

        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                data.add(new Object[]{
                    rs.getInt("idTransaksi"),
                    rs.getTimestamp("Tanggal"),
                    rs.getString("NamaPelanggan"),
                    rs.getString("NomorPolisi"),
                    rs.getInt("TotalLayanan"),
                    rs.getDouble("Total")
                });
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

    // DELETE - menghapus transaksi beserta detail layanannya
    public boolean hapus(int id) {
        String sqlDetail = "DELETE FROM `Detail Transaksi` WHERE idTransaksi=?";
        String sqlTransaksi = "DELETE FROM Transaksi WHERE idTransaksi=?";

        try {
            Connection con = getConnection();
            boolean autoCommit = con.getAutoCommit();
            con.setAutoCommit(false);

            try {
                try (PreparedStatement psDetail = con.prepareStatement(sqlDetail)) {
                    psDetail.setInt(1, id);
                    psDetail.executeUpdate();
                }

                try (PreparedStatement psTransaksi = con.prepareStatement(sqlTransaksi)) {
                    psTransaksi.setInt(1, id);
                    boolean berhasil = psTransaksi.executeUpdate() > 0;
                    con.commit();
                    return berhasil;
                }
            } catch (SQLException e) {
                con.rollback();
                System.out.println(e.getMessage());
                return false;
            } finally {
                con.setAutoCommit(autoCommit);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
