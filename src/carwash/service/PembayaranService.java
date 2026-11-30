package carwash.service;

import carwash.model.DetailTransaksi;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/** Logika perhitungan dan validasi pembayaran. */
public class PembayaranService {

    public static final String[] METODE = {"TUNAI", "QRIS", "TRANSFER"};

    public double hitungTotal(List<DetailTransaksi> items) {
        double total = 0;
        for (DetailTransaksi d : items) total += d.getHargaSatuan() * d.getJumlah();
        return total;
    }

    public double hitungKembalian(double total, double bayar) {
        return bayar - total;
    }

    public void validasi(double total, double bayar) {
        if (total <= 0) throw new IllegalArgumentException("Total transaksi harus lebih dari 0.");
        if (bayar < total) throw new IllegalArgumentException("Uang bayar kurang dari total tagihan.");
    }

    /** Mengubah teks seperti "50.000" atau "50000" menjadi angka. */
    public static double parseUang(String teks) {
        if (teks == null || teks.trim().isEmpty()) return 0;
        String bersih = teks.trim().replace("Rp", "").replace(" ", "").replace(".", "").replace(",", ".");
        return Double.parseDouble(bersih);
    }

    public static String formatRupiah(double nilai) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        nf.setMaximumFractionDigits(0);
        return nf.format(nilai);
    }
}
