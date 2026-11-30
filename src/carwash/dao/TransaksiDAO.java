package carwash.dao;

import carwash.config.Database;
import carwash.model.Transaksi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransaksiDAO {

    private static final String SELECT_JOIN =
            "SELECT t.*, p.nama AS nama_pelanggan, p.plat_nomor " +
            "FROM transaksi t JOIN pelanggan p ON t.id_pelanggan = p.id_pelanggan ";

    private Transaksi map(ResultSet rs) throws SQLException {
        Transaksi t = new Transaksi();
        t.setIdTransaksi(rs.getInt("id_transaksi"));
        t.setIdPelanggan(rs.getInt("id_pelanggan"));
        t.setNamaPelanggan(rs.getString("nama_pelanggan"));
        t.setPlatNomor(rs.getString("plat_nomor"));
        t.setTanggal(rs.getTimestamp("tanggal"));
        t.setTotal(rs.getDouble("total"));
        t.setBayar(rs.getDouble("bayar"));
        t.setKembalian(rs.getDouble("kembalian"));
        t.setMetodeBayar(rs.getString("metode_bayar"));
        t.setStatus(rs.getString("status"));
        return t;
    }

    /** Insert memakai koneksi dari luar agar bisa dipakai dalam satu database transaction. */
    public int insert(Connection c, Transaksi t) throws SQLException {
        String sql = "INSERT INTO transaksi(id_pelanggan, tanggal, total, bayar, kembalian, metode_bayar, status) " +
                     "VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, t.getIdPelanggan());
            ps.setTimestamp(2, t.getTanggal() != null ? t.getTanggal() : new Timestamp(System.currentTimeMillis()));
            ps.setDouble(3, t.getTotal());
            ps.setDouble(4, t.getBayar());
            ps.setDouble(5, t.getKembalian());
            ps.setString(6, t.getMetodeBayar());
            ps.setString(7, t.getStatus());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        throw new SQLException("Gagal mendapatkan ID transaksi.");
    }

    public void updateStatus(int idTransaksi, String status) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE transaksi SET status=? WHERE id_transaksi=?")) {
            ps.setString(1, status);
            ps.setInt(2, idTransaksi);
            ps.executeUpdate();
        }
    }

    public Transaksi getById(int id) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_JOIN + "WHERE t.id_transaksi=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public List<Transaksi> getAll() throws SQLException {
        List<Transaksi> list = new ArrayList<>();
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(SELECT_JOIN + "ORDER BY t.tanggal DESC")) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public List<Transaksi> cari(String keyword) throws SQLException {
        List<Transaksi> list = new ArrayList<>();
        String sql = SELECT_JOIN + "WHERE p.nama LIKE ? OR p.plat_nomor LIKE ? OR t.id_transaksi LIKE ? ORDER BY t.tanggal DESC";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            String k = "%" + keyword + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            ps.setString(3, k);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }
}
