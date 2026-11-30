package DAO;

import Config.KoneksiJDBC;
import model.pelanggan;
import java.sql.*;
import java.util.ArrayList;

public class pelangganDAO {

    private Connection getConnection() throws SQLException {
        if (KoneksiJDBC.con == null || KoneksiJDBC.con.isClosed()) {
            new KoneksiJDBC().config();
        }
        return KoneksiJDBC.con;
    }

    // CREATE
    public boolean tambah(pelanggan p) {
        return tambahDanKembalikanId(p) > 0;
    }

    // CREATE - mengembalikan id pelanggan yang baru dibuat
    public int tambahDanKembalikanId(pelanggan p) {
        String sql = "INSERT INTO Pelanggan (Nama, `No.Tlp`, Alamat) VALUES (?, ?, ?)";

        try (PreparedStatement ps = getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoTlp());
            ps.setString(3, p.getAlamat());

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

    // READ
    public ArrayList<pelanggan> getAll() {
        ArrayList<pelanggan> data = new ArrayList<>();
        String sql = "SELECT * FROM Pelanggan";

        try (Statement st = getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                pelanggan p = new pelanggan();

                p.setIdPelanggan(rs.getInt("idPelanggan"));
                p.setNama(rs.getString("Nama"));
                p.setNoTlp(rs.getString("No.Tlp"));
                p.setAlamat(rs.getString("Alamat"));

                data.add(p);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return data;
    }

    // READ - berdasarkan id
    public pelanggan getById(int id) {
        String sql = "SELECT * FROM Pelanggan WHERE idPelanggan=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    pelanggan p = new pelanggan();
                    p.setIdPelanggan(rs.getInt("idPelanggan"));
                    p.setNama(rs.getString("Nama"));
                    p.setNoTlp(rs.getString("No.Tlp"));
                    p.setAlamat(rs.getString("Alamat"));
                    return p;
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // READ - berdasarkan nama (pencarian tidak membedakan huruf besar/kecil)
    public pelanggan getByNama(String nama) {
        String sql = "SELECT * FROM Pelanggan WHERE LOWER(Nama)=LOWER(?) LIMIT 1";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, nama);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    pelanggan p = new pelanggan();
                    p.setIdPelanggan(rs.getInt("idPelanggan"));
                    p.setNama(rs.getString("Nama"));
                    p.setNoTlp(rs.getString("No.Tlp"));
                    p.setAlamat(rs.getString("Alamat"));
                    return p;
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // UPDATE
    public boolean update(pelanggan p) {
        String sql = "UPDATE Pelanggan SET Nama=?, `No.Tlp`=?, Alamat=? WHERE idPelanggan=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoTlp());
            ps.setString(3, p.getAlamat());
            ps.setInt(4, p.getIdPelanggan());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean hapus(int id) {
        String sql = "DELETE FROM Pelanggan WHERE idPelanggan=?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
