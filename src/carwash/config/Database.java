package carwash.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Pengelola koneksi MySQL. Sesuaikan URL, USER dan PASSWORD. */
public class Database {
    private static final String URL =
            "jdbc:mysql://localhost:3306/carwash_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Database() { }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL tidak ditemukan. Letakkan mysql-connector-j di folder lib/", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
