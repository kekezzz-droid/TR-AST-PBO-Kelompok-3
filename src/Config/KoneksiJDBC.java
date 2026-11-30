package Config; //yaaa

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class KoneksiJDBC {

    public static Connection con;
    public static Statement stm;

    public void config() {
        try {
            String url = "jdbc:mysql://127.0.0.1/tr_carwash";
            String user = "root";
            String pass = "";

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, pass);
            stm = con.createStatement();

            System.out.println("Koneksi Berhasil.....\n");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Koneksi Gagal.....");
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        KoneksiJDBC tr = new KoneksiJDBC();
        tr.config();

        if (con != null) {
            try {
                String sql = "SELECT * FROM Pelanggan";
                ResultSet rs = stm.executeQuery(sql);

                System.out.println("=== ISI DATA PELANGGAN ===");

                while (rs.next()) {
                    String id = rs.getString("idPelanggan");
                    String nama = rs.getString("Nama");
                    String noTlp = rs.getString("No.Tlp");
                    String alamat = rs.getString("Alamat");

                    System.out.println("ID Pelanggan : " + id);
                    System.out.println("Nama         : " + nama);
                    System.out.println("No. Tlp      : " + noTlp);
                    System.out.println("Alamat       : " + alamat);
                    System.out.println("---------------------------");
                }

                rs.close();
                stm.close();
                con.close();

            } catch (SQLException e) {
            System.out.println("GAGAL MENGAMBIL DATA");
            System.out.println(e.getMessage());
            }
        }
    }
}