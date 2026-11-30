package carwash.dao;

import carwash.config.Database;
import carwash.model.Pelanggan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PelangganDAO {

    private Pelanggan map(ResultSet rs) throws SQLException {
        return new Pelanggan(rs.getInt("id_pelanggan"), rs.getString("nama"),
                rs.getString("no_hp"), rs.getString("plat_nomor"), rs.getString("jenis_kendaraan"));
    }

    public void insert(Pelanggan p) throws SQLException {
        String sql = "INSERT INTO pelanggan(nama, no_hp, plat_nomor, jenis_kendaraan) VALUES (?,?,?,?)";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoHp());
            ps.setString(3, p.getPlatNomor());
            ps.setString(4, p.getJenisKendaraan());
            ps.executeUpdate();
        }
    }

    public void update(Pelanggan p) throws SQLException {
        String sql = "UPDATE pelanggan SET nama=?, no_hp=?, plat_nomor=?, jenis_kendaraan=? WHERE id_pelanggan=?";
        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoHp());
            ps.setString(3, p.getPlatNomor());
            ps.setString(4, p.getJenisKendaraan());
            ps.setInt(5, p.getIdPelanggan());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM pelanggan WHERE id_pelanggan=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Pelanggan getById(int id) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM pelanggan WHERE id_pelanggan=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public List<Pelanggan> getAll() throws SQLException {
        List<Pelanggan> list = new ArrayList<>();
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM pelanggan ORDER BY nama")) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public List<Pelanggan> cari(String keyword) throws SQLException {
        List<Pelanggan> list = new ArrayList<>();
        String sql = "SELECT * FROM pelanggan WHERE nama LIKE ? OR plat_nomor LIKE ? OR no_hp LIKE ? ORDER BY nama";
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
