package carwash.dao;

import carwash.config.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Query laporan. Hasil berupa baris Object[] siap dimasukkan ke JTable. */
public class LaporanDAO {

    /** Kolom: tanggal, jumlah transaksi, total pendapatan. Hanya transaksi LUNAS. */
    public List<Object[]> pendapatanHarian(Date dari, Date sampai) throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT DATE(tanggal) AS tgl, COUNT(*) AS jml, SUM(total) AS pendapatan " +
                     "FROM transaksi WHERE status='LUNAS' AND DATE(tanggal) BETWEEN ? AND ? " +
                     "GROUP BY DATE(tanggal) ORDER BY tgl";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, dari);
            ps.setDate(2, sampai);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new Object[]{rs.getDate("tgl"), rs.getInt("jml"), rs.getDouble("pendapatan")});
                }
            }
        }
        return rows;
    }

    /** Kolom: nama paket, jumlah terjual, total pendapatan. */
    public List<Object[]> paketTerlaris(Date dari, Date sampai) throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT p.nama_paket, SUM(d.jumlah) AS qty, SUM(d.subtotal) AS pendapatan " +
                     "FROM detail_transaksi d " +
                     "JOIN transaksi t ON d.id_transaksi = t.id_transaksi " +
                     "JOIN paket_layanan p ON d.id_paket = p.id_paket " +
                     "WHERE t.status='LUNAS' AND DATE(t.tanggal) BETWEEN ? AND ? " +
                     "GROUP BY p.id_paket, p.nama_paket ORDER BY qty DESC";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, dari);
            ps.setDate(2, sampai);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new Object[]{rs.getString("nama_paket"), rs.getInt("qty"), rs.getDouble("pendapatan")});
                }
            }
        }
        return rows;
    }
}
