package carwash.view;

import carwash.dao.PelangganDAO;
import carwash.model.Pelanggan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormPelanggan extends JFrame {
    private final PelangganDAO dao = new PelangganDAO();
    private final JTextField txtNama = new JTextField();
    private final JTextField txtHp = new JTextField();
    private final JTextField txtPlat = new JTextField();
    private final JComboBox<String> cmbJenis = new JComboBox<>(new String[]{"Mobil", "Motor", "Truk", "Lainnya"});
    private final JTextField txtCari = new JTextField(15);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama", "No. HP", "Plat Nomor", "Jenis Kendaraan"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private int selectedId = -1;

    public FormPelanggan() {
        setTitle("Data Pelanggan");
        setSize(760, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Form Pelanggan"));
        form.add(new JLabel("Nama")); form.add(txtNama);
        form.add(new JLabel("No. HP")); form.add(txtHp);
        form.add(new JLabel("Plat Nomor")); form.add(txtPlat);
        form.add(new JLabel("Jenis Kendaraan")); form.add(cmbJenis);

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

        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan Semua");
        JPanel cari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cari.add(new JLabel("Cari (nama/plat/HP):")); cari.add(txtCari); cari.add(btnCari); cari.add(btnSemua);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        center.add(cari, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);

        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersihkan());
        btnCari.addActionListener(e -> cari());
        btnSemua.addActionListener(e -> { txtCari.setText(""); loadData(); });
        txtCari.addActionListener(e -> cari());
        table.getSelectionModel().addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) pilihBaris(); });

        Tema.hias(this);
        loadData();
    }

    private void tampil(List<Pelanggan> list) {
        model.setRowCount(0);
        for (Pelanggan p : list) {
            model.addRow(new Object[]{p.getIdPelanggan(), p.getNama(), p.getNoHp(), p.getPlatNomor(), p.getJenisKendaraan()});
        }
    }

    private void loadData() {
        try { tampil(dao.getAll()); } catch (Exception ex) { error(ex); }
    }

    private void cari() {
        try { tampil(dao.cari(txtCari.getText().trim())); } catch (Exception ex) { error(ex); }
    }

    private void pilihBaris() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        selectedId = (int) model.getValueAt(row, 0);
        txtNama.setText(String.valueOf(model.getValueAt(row, 1)));
        txtHp.setText(String.valueOf(model.getValueAt(row, 2) == null ? "" : model.getValueAt(row, 2)));
        txtPlat.setText(String.valueOf(model.getValueAt(row, 3)));
        cmbJenis.setSelectedItem(String.valueOf(model.getValueAt(row, 4)));
    }

    private Pelanggan ambilForm() {
        String nama = txtNama.getText().trim();
        String plat = txtPlat.getText().trim().toUpperCase();
        if (nama.isEmpty() || plat.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan Plat Nomor wajib diisi.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return new Pelanggan(selectedId, nama, txtHp.getText().trim(), plat, (String) cmbJenis.getSelectedItem());
    }

    private void simpan() {
        Pelanggan p = ambilForm();
        if (p == null) return;
        try {
            dao.insert(p);
            JOptionPane.showMessageDialog(this, "Pelanggan berhasil disimpan.");
            bersihkan(); loadData();
        } catch (Exception ex) { error(ex); }
    }

    private void ubah() {
        if (selectedId < 0) { JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu."); return; }
        Pelanggan p = ambilForm();
        if (p == null) return;
        try {
            dao.update(p);
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
            bersihkan(); loadData();
        } catch (Exception ex) { error(ex); }
    }

    private void hapus() {
        if (selectedId < 0) { JOptionPane.showMessageDialog(this, "Pilih data pada tabel terlebih dahulu."); return; }
        if (JOptionPane.showConfirmDialog(this, "Hapus pelanggan ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            dao.delete(selectedId);
            bersihkan(); loadData();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus. Pelanggan kemungkinan sudah memiliki transaksi.\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihkan() {
        selectedId = -1;
        txtNama.setText(""); txtHp.setText(""); txtPlat.setText("");
        cmbJenis.setSelectedIndex(0);
        table.clearSelection();
    }

    private void error(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
