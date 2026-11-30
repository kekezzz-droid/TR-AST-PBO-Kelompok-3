package carwash.dao;

import carwash.config.Database;
import carwash.model.DetailTransaksi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetailTransaksiDAO {

    public void insert(Connection c, DetailTransaksi d) throws SQLException {
        String sql = "INSERT INTO detail_transaksi(id_transaksi, id_paket, jumlah, harga_satuan, subtotal) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, d.getIdTransaksi());
            ps.setInt(2, d.getIdPaket());
            ps.setInt(3, d.getJumlah());
            ps.setDouble(4, d.getHargaSatuan());
            ps.setDouble(5, d.getSubtotal());
            ps.executeUpdate();
        }
    }

    public List<DetailTransaksi> getByTransaksi(int idTransaksi) throws SQLException {
        List<DetailTransaksi> list = new ArrayList<>();
        String sql = "SELECT d.*, p.nama_paket FROM detail_transaksi d " +
                     "JOIN paket_layanan p ON d.id_paket = p.id_paket WHERE d.id_transaksi=? ORDER BY d.id_detail";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idTransaksi);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetailTransaksi d = new DetailTransaksi();
                    d.setIdDetail(rs.getInt("id_detail"));
                    d.setIdTransaksi(rs.getInt("id_transaksi"));
                    d.setIdPaket(rs.getInt("id_paket"));
                    d.setNamaPaket(rs.getString("nama_paket"));
                    d.setHargaSatuan(rs.getDouble("harga_satuan"));
                    d.setJumlah(rs.getInt("jumlah"));
                    d.setSubtotal(rs.getDouble("subtotal"));
                    list.add(d);
                }
            }
        }
        return list;
    }
}
