package minimarket.config;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 * IMPLEMENTASI SINGLETON PATTERN
 * Hanya ada satu koneksi database yang aktif.
 */
public class Database {
    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                // Sesuaikan username/password jika perlu
                connection = DriverManager.getConnection("jdbc:mysql://localhost/db_minimarket", "root", "");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Gagal Koneksi Database: " + e.getMessage());
            }
        }
        return connection;
    }
}