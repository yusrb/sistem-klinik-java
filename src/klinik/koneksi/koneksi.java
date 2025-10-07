package klinik.koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {
    private static Connection mysqlKonek;

    private static final String URL = "jdbc:mysql://localhost:3306/klinik_java?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    public static synchronized Connection getDB() {
        try {
            if (mysqlKonek == null || mysqlKonek.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                mysqlKonek = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal terhubung ke database: " + e.getMessage(), 
                                          "Peringatan", JOptionPane.ERROR_MESSAGE);
            mysqlKonek = null; // Reset koneksi jika gagal
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver MySQL tidak ditemukan: " + e.getMessage(), 
                                          "Peringatan", JOptionPane.ERROR_MESSAGE);
            mysqlKonek = null; // Reset koneksi jika gagal
        }
        return mysqlKonek;
    }
}