import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Transaksi {
    private int idKaryawan;
    private int totalHarga;

    // Konstruktor disesuaikan dengan tabel transaksi kamu
    public Transaksi(int hargaMenu, int jumlahBeli, int idKaryawan) {
        this.totalHarga = hargaMenu * jumlahBeli;
        this.idKaryawan = idKaryawan;
    }

    // Fungsi simpan ke database sesuai kolom: tanggal (otomatis), id_karyawan, total_harga
    public void simpanTransaksi() {
        // Kolom 'tanggal' kita isi pakai NOW() biar otomatis terisi waktu saat ini
        String sql = "INSERT INTO transaksi (tanggal, id_karyawan, total_harga) VALUES (NOW(), ?, ?)";
        
        try {
            Connection conn = Koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setInt(1, this.idKaryawan);
            ps.setInt(2, this.totalHarga);
            
            ps.executeUpdate();
            System.out.println("=========================================");
            System.out.println("         NOTA PEMBAYARAN CAFE            ");
            System.out.println("=========================================");
            System.out.println(" ID Karyawan : " + this.idKaryawan);
            System.out.println(" Total Bayar : Rp" + this.totalHarga);
            System.out.println("-----------------------------------------");
            System.out.println("  Status: Transaksi Berhasil Disimpan!   ");
            System.out.println("=========================================");
        } catch (SQLException e) {
            System.out.println("Gagal menyimpan transaksi: " + e.getMessage());
        }
    }
}