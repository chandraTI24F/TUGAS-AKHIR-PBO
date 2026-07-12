import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Menu {
    // Atribut yang sesuai dengan kolom di tabel database kita
    private String namaMenu;
    private int harga;
    private int stok;

    // Konstruktor untuk membuat objek menu baru
    public Menu(String namaMenu, int harga, int stok) {
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.stok = stok;
    }

    // Fungsi sakti untuk memasukkan menu kopi ke database XAMPP
    public void simpanKeDatabase() {
        String sql = "INSERT INTO menu (nama_menu, harga, stok) VALUES (?, ?, ?)";
        
        try {
            Connection conn = Koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, this.namaMenu);
            ps.setInt(2, this.harga);
            ps.setInt(3, this.stok);
            
            ps.executeUpdate();
            System.out.println("Sukses: Menu '" + this.namaMenu + "' berhasil ditambah ke cafe!");
        } catch (SQLException e) {
            System.out.println("Gagal menambah menu: " + e.getMessage());
        }
    }
    // Fungsi sakti untuk mengambil dan menampilkan semua menu dari database
    public static void tampilkanDaftarMenu() {
        String sql = "SELECT * FROM menu";
        
        try {
            Connection conn = Koneksi.getKoneksi();
            java.sql.Statement stmt = conn.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql);
            
            System.out.println("\n=== DAFTAR MENU CAFE KITA ===");
            System.out.printf("%-5s | %-20s | %-10s | %-5s\n", "ID", "Nama Menu", "Harga", "Stok");
            System.out.println("---------------------------------------------------");
            
            while (rs.next()) {
                int id = rs.getInt("id_menu");
                String nama = rs.getString("nama_menu");
                int harga = rs.getInt("harga");
                int stok = rs.getInt("stok");
                
                System.out.printf("%-5d | %-20s | Rp%-8d | %-5d\n", id, nama, harga, stok);
            }
            System.out.println("---------------------------------------------------");
        } catch (SQLException e) {
            System.out.println("Gagal mengambil data menu: " + e.getMessage());
        }
    }
}
