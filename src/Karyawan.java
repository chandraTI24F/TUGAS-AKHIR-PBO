import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Karyawan {
    private String namaKaryawan;
    private String peran; // Contoh: Kasir, Barista, Manajer

    // Konstruktor Karyawan
    public Karyawan(String namaKaryawan, String peran) {
        this.namaKaryawan = namaKaryawan;
        this.peran = peran;
    }

    // Fungsi untuk mendaftarkan karyawan baru ke database
    public void simpanKeDatabase() {
        // Anggap saja nama tabel di database kamu adalah 'karyawan'
        // dengan kolom 'nama_karyawan' dan 'peran'
        String sql = "INSERT INTO karyawan (nama_karyawan, role) VALUES (?, ?)";
        
        try {
            Connection conn = Koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, this.namaKaryawan);
            ps.setString(2, this.peran);
            
            ps.executeUpdate();
            System.out.println("Sukses: Karyawan '" + this.namaKaryawan + "' sebagai " + this.peran + " berhasil didaftarkan!");
        } catch (SQLException e) {
            System.out.println("Gagal menambah karyawan: " + e.getMessage());
        }
    }
}
