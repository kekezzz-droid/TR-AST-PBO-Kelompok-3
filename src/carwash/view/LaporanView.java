package carwash.view;

import carwash.dao.LaporanDAO;
import carwash.service.PembayaranService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class LaporanView extends JFrame {
    private final LaporanDAO dao = new LaporanDAO();
    private final JTextField txtDari = new JTextField(LocalDate.now().withDayOfMonth(1).toString(), 10);
    private final JTextField txtSampai = new JTextField(LocalDate.now().toString(), 10);
    private final JLabel lblTotal = new JLabel("Total Pendapatan: Rp0");

    private final DefaultTableModel modelHarian = new DefaultTableModel(
            new String[]{"Tanggal", "Jumlah Transaksi", "Pendapatan"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final DefaultTableModel modelPaket = new DefaultTableModel(
            new String[]{"Paket Layanan", "Jumlah Terjual", "Pendapatan"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    public LaporanView() {
        setTitle("Laporan Pendapatan");
        setSize(700, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JButton btnTampil = new JButton("Tampilkan");
        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Dari (yyyy-MM-dd):")); atas.add(txtDari);
        atas.add(new JLabel("Sampai:")); atas.add(txtSampai);
        atas.add(btnTampil);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Pendapatan Harian", new JScrollPane(new JTable(modelHarian)));
        tabs.addTab("Paket Terlaris", new JScrollPane(new JTable(modelPaket)));

        lblTotal.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 8));
        bawah.add(lblTotal);

        add(atas, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        btnTampil.addActionListener(e -> tampilkan());
        Tema.hias(this);
        tampilkan();
    }

    private void tampilkan() {
        Date dari, sampai;
        try {
            dari = Date.valueOf(txtDari.getText().trim());
            sampai = Date.valueOf(txtSampai.getText().trim());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus yyyy-MM-dd, contoh 2026-11-27.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (dari.after(sampai)) {
            JOptionPane.showMessageDialog(this, "Tanggal awal tidak boleh setelah tanggal akhir.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            modelHarian.setRowCount(0);
            double total = 0;
            List<Object[]> harian = dao.pendapatanHarian(dari, sampai);
            for (Object[] r : harian) {
                total += (Double) r[2];
                modelHarian.addRow(new Object[]{r[0], r[1], PembayaranService.formatRupiah((Double) r[2])});
            }
            modelPaket.setRowCount(0);
            for (Object[] r : dao.paketTerlaris(dari, sampai)) {
                modelPaket.addRow(new Object[]{r[0], r[1], PembayaranService.formatRupiah((Double) r[2])});
            }
            lblTotal.setText("Total Pendapatan: " + PembayaranService.formatRupiah(total));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
