import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection koneksi;

    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
                // Ini alamat rumah database cafe kita di XAMPP
                String url = "jdbc:mysql://localhost:3306/db_cafe"; 
                String user = "root";
                String password = "";
                
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                koneksi = DriverManager.getConnection(url, user, password);
                System.out.println("Hore! Koneksi ke Database Berhasil!");
            } catch (SQLException e) {
                System.out.println("Aduh, Koneksi Gagal: " + e.getMessage());
            }
        }
        return koneksi;
    }
}