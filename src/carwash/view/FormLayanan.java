package carwash.view;

import carwash.dao.PaketLayananDAO;
import carwash.model.PaketLayanan;
import carwash.service.PembayaranService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FormLayanan extends JFrame {
    private final PaketLayananDAO dao = new PaketLayananDAO();
    private final JTextField txtNama = new JTextField();
    private final JTextField txtHarga = new JTextField();
    private final JTextField txtDeskripsi = new JTextField();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama Paket", "Harga", "Deskripsi"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private int selectedId = -1;

    public FormLayanan() {
        setTitle("Paket Layanan");
        setSize(720, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Form Paket Layanan"));
        form.add(new JLabel("Nama Paket")); form.add(txtNama);
        form.add(new JLabel("Harga (Rp)")); form.add(txtHarga);
        form.add(new JLabel("Deskripsi")); form.add(txtDeskripsi);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        btnPanel.add(btnSimpan); btnPanel.add(btnUbah); btnPanel.add(btnHapus); btnPanel.add(btnBersih);

        JPanel north = new JPanel(new BorderLayout());
        north.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        north.add(form, BorderLayout.CENTER);
        north.add(btnPanel, BorderLayout.SOUTH);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        center.add(new JScrollPane(table), BorderLayout.CENTER);

        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersihkan());
        table.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) pilihBaris(); });

        Tema.hias(this);
        loadData();
    }

    private void loadData() {
        try {
            model.setRowCount(0);
            for (PaketLayanan p : dao.getAll()) {
                model.addRow(new Object[]{p.getIdPaket(), p.getNamaPaket(),
                        PembayaranService.formatRupiah(p.getHarga()), p.getDeskripsi()});
            }
        } catch (Exception ex) { error(ex); }
    }

    private void pilihBaris() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        selectedId = (int) model.getValueAt(row, 0);
        try {
            PaketLayanan p = dao.getById(selectedId);
            if (p == null) return;
            txtNama.setText(p.getNamaPaket());
            txtHarga.setText(String.valueOf((long) p.getHarga()));
            txtDeskripsi.setText(p.getDeskripsi() == null ? "" : p.getDeskripsi());
        } catch (Exception ex) { error(ex); }
    }

    private PaketLayanan ambilForm() {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama paket wajib diisi.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double harga;
        try {
            harga = PembayaranService.parseUang(txtHarga.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (harga <= 0) {
            JOptionPane.showMessageDialog(this, "Harga harus lebih dari 0.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return new PaketLayanan(selectedId, nama, harga, txtDeskripsi.getText().trim());
    }

    private void simpan() {
        PaketLayanan p = ambilForm();
        if (p == null) return;
        try {
            dao.insert(p);
            JOptionPane.showMessageDialog(this, "Paket berhasil disimpan.");
            bersihkan(); loadData();
        } catch (Exception ex) { error(ex); }
    }

    private void ubah() {
        if (selectedId < 0) { JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu."); return; }
        PaketLayanan p = ambilForm();
        if (p == null) return;
        try {
            dao.update(p);
            JOptionPane.showMessageDialog(this, "Paket berhasil diubah.");
            bersihkan(); loadData();
        } catch (Exception ex) { error(ex); }
    }

    private void hapus() {
        if (selectedId < 0) { JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu."); return; }
        if (JOptionPane.showConfirmDialog(this, "Hapus paket ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            dao.delete(selectedId);
            bersihkan(); loadData();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus. Paket kemungkinan sudah dipakai di transaksi.\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihkan() {
        selectedId = -1;
        txtNama.setText(""); txtHarga.setText(""); txtDeskripsi.setText("");
        table.clearSelection();
    }

    private void error(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
