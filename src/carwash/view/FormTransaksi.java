package carwash.view;

import carwash.dao.PaketLayananDAO;
import carwash.dao.PelangganDAO;
import carwash.model.DetailTransaksi;
import carwash.model.PaketLayanan;
import carwash.model.Pelanggan;
import carwash.model.Transaksi;
import carwash.service.PembayaranService;
import carwash.service.TransaksiService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FormTransaksi extends JFrame {
    private final PelangganDAO pelangganDAO = new PelangganDAO();
    private final PaketLayananDAO paketDAO = new PaketLayananDAO();
    private final TransaksiService transaksiService = new TransaksiService();
    private final PembayaranService pembayaranService = new PembayaranService();
    private final List<DetailTransaksi> keranjang = new ArrayList<>();

    private final JComboBox<Pelanggan> cmbPelanggan = new JComboBox<>();
    private final JComboBox<PaketLayanan> cmbPaket = new JComboBox<>();
    private final JSpinner spnJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
    private final JComboBox<String> cmbMetode = new JComboBox<>(PembayaranService.METODE);
    private final JTextField txtBayar = new JTextField();
    private final JLabel lblTotal = new JLabel("Rp0");
    private final JLabel lblKembali = new JLabel("Rp0");
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Paket", "Harga", "Jumlah", "Subtotal"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public FormTransaksi() {
        setTitle("Transaksi Baru");
        setSize(780, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ---- bagian atas: pilih pelanggan & layanan
        JPanel atas = new JPanel(new GridLayout(0, 2, 8, 8));
        atas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 0, 10),
                BorderFactory.createTitledBorder("Pilih Pelanggan & Layanan")));
        atas.add(new JLabel("Pelanggan")); atas.add(cmbPelanggan);
        atas.add(new JLabel("Paket Layanan")); atas.add(cmbPaket);
        atas.add(new JLabel("Jumlah")); atas.add(spnJumlah);

        JButton btnTambah = new JButton("Tambah ke Daftar");
        JButton btnHapusItem = new JButton("Hapus Item");
        JButton btnMuat = new JButton("Muat Ulang Data");
        JPanel aksiItem = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        aksiItem.add(btnTambah); aksiItem.add(btnHapusItem); aksiItem.add(btnMuat);

        JPanel north = new JPanel(new BorderLayout());
        north.add(atas, BorderLayout.CENTER);
        north.add(aksiItem, BorderLayout.SOUTH);

        // ---- tengah: tabel
        JPanel tengah = new JPanel(new BorderLayout());
        tengah.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        tengah.add(new JScrollPane(table), BorderLayout.CENTER);

        // ---- bawah: pembayaran
        Font besar = new Font(Font.SANS_SERIF, Font.BOLD, 18);
        lblTotal.setFont(besar);
        lblKembali.setFont(besar);

        JPanel bayar = new JPanel(new GridLayout(0, 2, 8, 8));
        bayar.setBorder(BorderFactory.createTitledBorder("Pembayaran"));
        bayar.add(new JLabel("Total Tagihan")); bayar.add(lblTotal);
        bayar.add(new JLabel("Metode Bayar")); bayar.add(cmbMetode);
        bayar.add(new JLabel("Uang Bayar (Rp)")); bayar.add(txtBayar);
        bayar.add(new JLabel("Kembalian")); bayar.add(lblKembali);

        JButton btnSimpan = new JButton("Simpan & Cetak Nota");
        JButton btnReset = new JButton("Reset");
        JPanel btnBawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        btnBawah.add(btnSimpan); btnBawah.add(btnReset);

        JPanel selatan = new JPanel(new BorderLayout());
        selatan.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        selatan.add(bayar, BorderLayout.CENTER);
        selatan.add(btnBawah, BorderLayout.SOUTH);

        add(north, BorderLayout.NORTH);
        add(tengah, BorderLayout.CENTER);
        add(selatan, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahItem());
        btnHapusItem.addActionListener(e -> hapusItem());
        btnMuat.addActionListener(e -> muatCombo());
        btnSimpan.addActionListener(e -> simpan());
        btnReset.addActionListener(e -> reset());
        cmbMetode.addActionListener(e -> metodeBerubah());
        txtBayar.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override public void keyReleased(java.awt.event.KeyEvent e) { hitungKembali(); }
        });

        Tema.hias(this);
        lblKembali.setForeground(Tema.SUKSES);
        muatCombo();
    }

    private void muatCombo() {
        try {
            cmbPelanggan.removeAllItems();
            for (Pelanggan p : pelangganDAO.getAll()) cmbPelanggan.addItem(p);
            cmbPaket.removeAllItems();
            for (PaketLayanan p : paketDAO.getAll()) cmbPaket.addItem(p);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tambahItem() {
        PaketLayanan p = (PaketLayanan) cmbPaket.getSelectedItem();
        if (p == null) { JOptionPane.showMessageDialog(this, "Belum ada paket layanan."); return; }
        int jml = (Integer) spnJumlah.getValue();
        for (DetailTransaksi d : keranjang) {          // paket sama -> tambah jumlah
            if (d.getIdPaket() == p.getIdPaket()) {
                d.setJumlah(d.getJumlah() + jml);
                refreshKeranjang();
                return;
            }
        }
        keranjang.add(new DetailTransaksi(p.getIdPaket(), p.getNamaPaket(), jml, p.getHarga()));
        refreshKeranjang();
    }

    private void hapusItem() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih item pada tabel."); return; }
        keranjang.remove(row);
        refreshKeranjang();
    }

    private void refreshKeranjang() {
        model.setRowCount(0);
        for (DetailTransaksi d : keranjang) {
            model.addRow(new Object[]{d.getNamaPaket(), PembayaranService.formatRupiah(d.getHargaSatuan()),
                    d.getJumlah(), PembayaranService.formatRupiah(d.getSubtotal())});
        }
        lblTotal.setText(PembayaranService.formatRupiah(pembayaranService.hitungTotal(keranjang)));
        metodeBerubah();
    }

    private void metodeBerubah() {
        boolean tunai = "TUNAI".equals(cmbMetode.getSelectedItem());
        txtBayar.setEnabled(tunai);
        if (!tunai) txtBayar.setText(String.valueOf((long) pembayaranService.hitungTotal(keranjang)));
        hitungKembali();
    }

    private void hitungKembali() {
        try {
            double total = pembayaranService.hitungTotal(keranjang);
            double bayar = PembayaranService.parseUang(txtBayar.getText());
            lblKembali.setText(PembayaranService.formatRupiah(Math.max(0, pembayaranService.hitungKembalian(total, bayar))));
        } catch (NumberFormatException ex) {
            lblKembali.setText("Rp0");
        }
    }

    private void simpan() {
        Pelanggan pel = (Pelanggan) cmbPelanggan.getSelectedItem();
        if (pel == null) { JOptionPane.showMessageDialog(this, "Pilih pelanggan. Tambahkan dulu di menu Data Pelanggan."); return; }
        if (keranjang.isEmpty()) { JOptionPane.showMessageDialog(this, "Tambahkan minimal satu layanan."); return; }

        double bayar;
        try {
            bayar = PembayaranService.parseUang(txtBayar.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Uang bayar harus berupa angka.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Transaksi t = new Transaksi();
        t.setIdPelanggan(pel.getIdPelanggan());
        t.setMetodeBayar((String) cmbMetode.getSelectedItem());
        t.setBayar(bayar);
        try {
            int id = transaksiService.simpanTransaksi(t, keranjang);
            new NotaView(this, id).setVisible(true);
            reset();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan transaksi:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reset() {
        keranjang.clear();
        txtBayar.setText("");
        spnJumlah.setValue(1);
        refreshKeranjang();
    }
}
