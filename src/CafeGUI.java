import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class CafeGUI extends JFrame {
    private JTextField txtIdMenu, txtJumlah, txtIdKaryawan;
    private JTextArea areaNota;
    private JButton btnTransaksasi;

    public CafeGUI() {
        setTitle("Sistem Manajemen & Transaksi Cafe Kita");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(4, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelInput.add(new JLabel("ID Menu (Kopi):"));
        txtIdMenu = new JTextField();
        panelInput.add(txtIdMenu);

        panelInput.add(new JLabel("Jumlah Beli:"));
        txtJumlah = new JTextField();
        panelInput.add(txtJumlah);

        panelInput.add(new JLabel("ID Karyawan (Kasir):"));
        txtIdKaryawan = new JTextField();
        panelInput.add(txtIdKaryawan);

        btnTransaksasi = new JButton("Proses & Simpan Transaksi");
        panelInput.add(btnTransaksasi);
        
        add(panelInput, BorderLayout.NORTH);

        areaNota = new JTextArea();
        areaNota.setEditable(false);
        areaNota.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(areaNota), BorderLayout.CENTER);

        btnTransaksasi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesTransaksi();
            }
        });
    }

    private void prosesTransaksi() {
        try {
            int idMenu = Integer.parseInt(txtIdMenu.getText());
            int jumlah = Integer.parseInt(txtJumlah.getText());
            int idKaryawan = Integer.parseInt(txtIdKaryawan.getText());

            Connection conn = Koneksi.getKoneksi();
            
            String sqlMenu = "SELECT nama_menu, harga FROM menu WHERE id_menu = ?";
            PreparedStatement psMenu = conn.prepareStatement(sqlMenu);
            psMenu.setInt(1, idMenu);
            ResultSet rsMenu = psMenu.executeQuery();

            if (rsMenu.next()) {
                String namaMenu = rsMenu.getString("nama_menu");
                int harga = rsMenu.getInt("harga");
                int totalHarga = harga * jumlah;

                String sqlTrans = "INSERT INTO transaksi (tanggal, id_karyawan, total_harga) VALUES (NOW(), ?, ?)";
                PreparedStatement psTrans = conn.prepareStatement(sqlTrans, Statement.RETURN_GENERATED_KEYS);
                psTrans.setInt(1, idKaryawan);
                psTrans.setInt(2, totalHarga);
                psTrans.executeUpdate();

                ResultSet rsKeys = psTrans.getGeneratedKeys();
                int idTransaksiBaru = 0;
                if (rsKeys.next()) {
                    idTransaksiBaru = rsKeys.getInt(1);
                }

                String sqlDetail = "INSERT INTO detail_transaksi (id_transaksi, id_menu, jumlah, subtotal) VALUES (?, ?, ?, ?)";
                PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
                psDetail.setInt(1, idTransaksiBaru);
                psDetail.setInt(2, idMenu);
                psDetail.setInt(3, jumlah);
                psDetail.setInt(4, totalHarga);
                psDetail.executeUpdate();

                areaNota.setText("");
                areaNota.append("=========================================\n");
                areaNota.append("         NOTA PEMBAYARAN GUI CAFE        \n");
                areaNota.append("=========================================\n");
                areaNota.append(" ID Transaksi : " + idTransaksiBaru + "\n");
                areaNota.append(" Kasir (ID)   : " + idKaryawan + "\n");
                areaNota.append(" Menu         : " + namaMenu + "\n");
                areaNota.append(" Harga Satuan : Rp" + harga + "\n");
                areaNota.append(" Jumlah Beli  : " + jumlah + " cup\n");
                areaNota.append("-----------------------------------------\n");
                areaNota.append(" TOTAL BAYAR  : Rp" + totalHarga + "\n");
                areaNota.append("=========================================\n");
                areaNota.append(" STATUS: SUKSES DISIMPAN KE 4 TABEL DB!\n");

                JOptionPane.showMessageDialog(this, "Transaksi Berhasil Disimpan!");
            } else {
                JOptionPane.showMessageDialog(this, "ID Menu tidak ditemukan!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}