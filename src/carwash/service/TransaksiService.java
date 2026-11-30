package carwash.service;

import carwash.config.Database;
import carwash.dao.DetailTransaksiDAO;
import carwash.dao.TransaksiDAO;
import carwash.model.DetailTransaksi;
import carwash.model.Transaksi;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

/** Menyimpan transaksi + detailnya secara atomik (commit / rollback). */
public class TransaksiService {
    private final TransaksiDAO transaksiDAO = new TransaksiDAO();
    private final DetailTransaksiDAO detailDAO = new DetailTransaksiDAO();
    private final PembayaranService pembayaran = new PembayaranService();

    /** @return ID transaksi yang baru dibuat */
    public int simpanTransaksi(Transaksi t, List<DetailTransaksi> items) throws SQLException {
        if (t.getIdPelanggan() <= 0) throw new IllegalArgumentException("Pelanggan belum dipilih.");
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("Belum ada layanan yang dipilih.");

        double total = pembayaran.hitungTotal(items);
        if (!"TUNAI".equals(t.getMetodeBayar())) t.setBayar(total);   // non-tunai: dibayar pas
        pembayaran.validasi(total, t.getBayar());

        t.setTotal(total);
        t.setKembalian(pembayaran.hitungKembalian(total, t.getBayar()));
        t.setStatus("LUNAS");
        t.setTanggal(new Timestamp(System.currentTimeMillis()));

        Connection c = Database.getConnection();
        try {
            c.setAutoCommit(false);
            int idTrx = transaksiDAO.insert(c, t);
            for (DetailTransaksi d : items) {
                d.setIdTransaksi(idTrx);
                d.setSubtotal(d.getHargaSatuan() * d.getJumlah());
                detailDAO.insert(c, d);
            }
            c.commit();
            return idTrx;
        } catch (SQLException | RuntimeException e) {
            c.rollback();
            throw e;
        } finally {
            c.setAutoCommit(true);
            c.close();
        }
    }

    public Transaksi getTransaksi(int id) throws SQLException { return transaksiDAO.getById(id); }

    public List<DetailTransaksi> getDetail(int id) throws SQLException { return detailDAO.getByTransaksi(id); }

    public List<Transaksi> getRiwayat(String keyword) throws SQLException {
        return (keyword == null || keyword.trim().isEmpty()) ? transaksiDAO.getAll() : transaksiDAO.cari(keyword.trim());
    }

    public void batalkan(int idTransaksi) throws SQLException { transaksiDAO.updateStatus(idTransaksi, "BATAL"); }
}
