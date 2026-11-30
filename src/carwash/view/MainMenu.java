package carwash.view;

import javax.swing.*;
import java.awt.*;

/** Menu utama aplikasi Carwash. Jalankan class ini. */
public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Aplikasi Carwash");
        setSize(420, 460);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("SISTEM MANAJEMEN CARWASH", SwingConstants.CENTER);
        judul.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        judul.setBorder(BorderFactory.createEmptyBorder(16, 10, 6, 10));
        add(judul, BorderLayout.NORTH);

        JPanel menu = new JPanel(new GridLayout(0, 1, 10, 10));
        menu.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        menu.add(tombol("Transaksi Baru", () -> new FormTransaksi().setVisible(true)));
        menu.add(tombol("Data Pelanggan", () -> new FormPelanggan().setVisible(true)));
        menu.add(tombol("Paket Layanan", () -> new FormLayanan().setVisible(true)));
        menu.add(tombol("Riwayat Transaksi", () -> new RiwayatView().setVisible(true)));
        menu.add(tombol("Laporan", () -> new LaporanView().setVisible(true)));
        menu.add(tombol("Keluar", () -> {
            if (JOptionPane.showConfirmDialog(this, "Keluar dari aplikasi?", "Konfirmasi",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) System.exit(0);
        }));
        add(menu, BorderLayout.CENTER);

        // tampilan: latar gelap elegan untuk menu utama
        Tema.hias(this);
        getContentPane().setBackground(Tema.NAVY);
        menu.setBackground(Tema.NAVY);
        judul.setForeground(Color.WHITE);
        Tema.renggang(judul);
    }

    private JButton tombol(String teks, Runnable aksi) {
        JButton b = new JButton(teks);
        b.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        b.addActionListener(e -> aksi.run());
        return b;
    }

    public static void main(String[] args) {
        Tema.pasang();
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
