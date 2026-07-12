import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        // Menjalankan GUI di thread yang aman
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                CafeGUI tampilan = new CafeGUI();
                tampilan.setVisible(true); // Memunculkan window aplikasi
            }
        });
    }
}