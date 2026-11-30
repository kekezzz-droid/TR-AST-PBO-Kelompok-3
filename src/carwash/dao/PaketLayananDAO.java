package carwash.dao;

import carwash.config.Database;
import carwash.model.PaketLayanan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaketLayananDAO {

    private PaketLayanan map(ResultSet rs) throws SQLException {
        return new PaketLayanan(rs.getInt("id_paket"), rs.getString("nama_paket"),
                rs.getDouble("harga"), rs.getString("deskripsi"));
    }

    public void insert(PaketLayanan p) throws SQLException {
        String sql = "INSERT INTO paket_layanan(nama_paket, harga, deskripsi) VALUES (?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNamaPaket());
            ps.setDouble(2, p.getHarga());
            ps.setString(3, p.getDeskripsi());
            ps.executeUpdate();
        }
    }

    public void update(PaketLayanan p) throws SQLException {
        String sql = "UPDATE paket_layanan SET nama_paket=?, harga=?, deskripsi=? WHERE id_paket=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNamaPaket());
            ps.setDouble(2, p.getHarga());
            ps.setString(3, p.getDeskripsi());
            ps.setInt(4, p.getIdPaket());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM paket_layanan WHERE id_paket=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public PaketLayanan getById(int id) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM paket_layanan WHERE id_paket=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public List<PaketLayanan> getAll() throws SQLException {
        List<PaketLayanan> list = new ArrayList<>();
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM paket_layanan ORDER BY harga")) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }
}
