package model;

import java.sql.Timestamp;

public class transaksi {
    private int idTransaksi;
    private int idPelanggan;
    private Timestamp tanggal;
    private double total;
    private String statusPembayaran;
    private String statusPengerjaan;
    private String catatan;
    private String nomorPolisiMobil;

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public int getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(int idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public Timestamp getTanggal() {
        return tanggal;
    }

    public void setTanggal(Timestamp tanggal) {
        this.tanggal = tanggal;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        this.statusPembayaran = statusPembayaran;
    }

    public String getStatusPengerjaan() {
        return statusPengerjaan;
    }

    public void setStatusPengerjaan(String statusPengerjaan) {
        this.statusPengerjaan = statusPengerjaan;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public String getNomorPolisiMobil() {
        return nomorPolisiMobil;
    }

    public void setNomorPolisiMobil(String nomorPolisiMobil) {
        this.nomorPolisiMobil = nomorPolisiMobil;
    }
}