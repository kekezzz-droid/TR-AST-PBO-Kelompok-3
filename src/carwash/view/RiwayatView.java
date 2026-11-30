package carwash.view;

import carwash.model.Transaksi;
import carwash.service.PembayaranService;
import carwash.service.TransaksiService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;

public class RiwayatView extends JFrame {
    private final TransaksiService service = new TransaksiService();
    private final JTextField txtCari = new JTextField(18);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Tanggal", "Pelanggan", "Plat", "Total", "Metode", "Status"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public RiwayatView() {
        setTitle("Riwayat Transaksi");
        setSize(860, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan Semua");
        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Cari (ID/nama/plat):")); atas.add(txtCari); atas.add(btnCari); atas.add(btnSemua);

        JButton btnNota = new JButton("Lihat Nota");
        JButton btnBatal = new JButton("Batalkan Transaksi");
        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        bawah.add(btnNota); bawah.add(btnBatal);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);

        btnCari.addActionListener(e -> load());
        txtCari.addActionListener(e -> load());
        btnSemua.addActionListener(e -> { txtCari.setText(""); load(); });
        btnNota.addActionListener(e -> lihatNota());
        btnBatal.addActionListener(e -> batalkan());
        table.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { if (e.getClickCount() == 2) lihatNota(); }
        });

        Tema.hias(this);
        load();
    }

    private void load() {
        try {
            model.setRowCount(0);
            SimpleDateFormat f = new SimpleDateFormat("dd-MM-yyyy HH:mm");
            for (Transaksi t : service.getRiwayat(txtCari.getText())) {
                model.addRow(new Object[]{t.getIdTransaksi(), f.format(t.getTanggal()), t.getNamaPelanggan(),
                        t.getPlatNomor(), PembayaranService.formatRupiah(t.getTotal()), t.getMetodeBayar(), t.getStatus()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int idTerpilih() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih transaksi pada tabel."); return -1; }
        return (int) model.getValueAt(row, 0);
    }

    private void lihatNota() {
        int id = idTerpilih();
        if (id > 0) new NotaView(this, id).setVisible(true);
    }

    private void batalkan() {
        int id = idTerpilih();
        if (id < 0) return;
        if (JOptionPane.showConfirmDialog(this, "Batalkan transaksi #" + id + "?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            service.batalkan(id);
            load();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
