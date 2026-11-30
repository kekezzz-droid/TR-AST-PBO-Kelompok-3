package carwash.view;

import carwash.model.DetailTransaksi;
import carwash.model.Transaksi;
import carwash.service.PembayaranService;
import carwash.service.TransaksiService;

import javax.swing.*;
import java.awt.*;
import java.awt.print.PrinterException;
import java.text.SimpleDateFormat;
import java.util.List;

/** Dialog nota / struk transaksi. */
public class NotaView extends JDialog {
    private static final int LEBAR = 42;
    private final JTextArea area = new JTextArea();

    public NotaView(Window owner, int idTransaksi) {
        super(owner, "Nota Transaksi #" + idTransaksi, ModalityType.APPLICATION_MODAL);
        setSize(420, 560);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(8, 8));

        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        area.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton btnCetak = new JButton("Cetak");
        JButton btnTutup = new JButton("Tutup");
        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        bawah.add(btnCetak); bawah.add(btnTutup);
        add(bawah, BorderLayout.SOUTH);

        btnCetak.addActionListener(e -> {
            try { area.print(); }
            catch (PrinterException ex) { JOptionPane.showMessageDialog(this, "Gagal mencetak: " + ex.getMessage()); }
        });
        btnTutup.addActionListener(e -> dispose());
        Tema.hias(this);

        try {
            TransaksiService service = new TransaksiService();
            Transaksi t = service.getTransaksi(idTransaksi);
            if (t == null) { area.setText("Transaksi tidak ditemukan."); return; }
            area.setText(susunNota(t, service.getDetail(idTransaksi)));
            area.setCaretPosition(0);
        } catch (Exception ex) {
            area.setText("Gagal memuat nota:\n" + ex.getMessage());
        }
    }

    private String susunNota(Transaksi t, List<DetailTransaksi> items) {
        StringBuilder sb = new StringBuilder();
        String garis = repeat('=', LEBAR) + "\n";
        String strip = repeat('-', LEBAR) + "\n";

        sb.append(tengah("CARWASH")).append("\n");
        sb.append(tengah("Jasa Cuci Kendaraan")).append("\n");
        sb.append(garis);
        sb.append(String.format("No. Nota  : %06d%n", t.getIdTransaksi()));
        sb.append("Tanggal   : ").append(new SimpleDateFormat("dd-MM-yyyy HH:mm").format(t.getTanggal())).append("\n");
        sb.append("Pelanggan : ").append(t.getNamaPelanggan()).append("\n");
        sb.append("Plat      : ").append(t.getPlatNomor()).append("\n");
        sb.append("Status    : ").append(t.getStatus()).append("\n");
        sb.append(strip);

        for (DetailTransaksi d : items) {
            sb.append(d.getNamaPaket()).append("\n");
            String kiri = "  " + d.getJumlah() + " x " + PembayaranService.formatRupiah(d.getHargaSatuan());
            sb.append(kanan(kiri, PembayaranService.formatRupiah(d.getSubtotal())));
        }
        sb.append(strip);
        sb.append(kanan("TOTAL", PembayaranService.formatRupiah(t.getTotal())));
        sb.append(kanan("Metode (" + t.getMetodeBayar() + ")", PembayaranService.formatRupiah(t.getBayar())));
        sb.append(kanan("Kembalian", PembayaranService.formatRupiah(t.getKembalian())));
        sb.append(garis);
        sb.append(tengah("Terima kasih atas kunjungan Anda")).append("\n");
        return sb.toString();
    }

    private String kanan(String kiri, String kananTeks) {
        int spasi = Math.max(1, LEBAR - kiri.length() - kananTeks.length());
        return kiri + repeat(' ', spasi) + kananTeks + "\n";
    }

    private String tengah(String teks) {
        int pad = Math.max(0, (LEBAR - teks.length()) / 2);
        return repeat(' ', pad) + teks;
    }

    private String repeat(char c, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(c);
        return sb.toString();
    }
}
