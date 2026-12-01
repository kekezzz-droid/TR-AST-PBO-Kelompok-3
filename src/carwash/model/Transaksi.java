package carwash.model;

import java.sql.Timestamp;

public class Transaksi {
    private int idTransaksi;
    private int idPelanggan;
    private String namaPelanggan;   // untuk tampilan (hasil JOIN)
    private String platNomor;       // untuk tampilan (hasil JOIN)
    private Timestamp tanggal;
    private double total;
    private double bayar;
    private double kembalian;
    private String metodeBayar = "TUNAI";
    private String status = "LUNAS";

    public int getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(int idTransaksi) { this.idTransaksi = idTransaksi; }
    public int getIdPelanggan() { return idPelanggan; }
    public void setIdPelanggan(int idPelanggan) { this.idPelanggan = idPelanggan; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public void setNamaPelanggan(String namaPelanggan) { this.namaPelanggan = namaPelanggan; }
    public String getPlatNomor() { return platNomor; }
    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }
    public Timestamp getTanggal() { return tanggal; }
    public void setTanggal(Timestamp tanggal) { this.tanggal = tanggal; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public double getBayar() { return bayar; }
    public void setBayar(double bayar) { this.bayar = bayar; }
    public double getKembalian() { return kembalian; }
    public void setKembalian(double kembalian) { this.kembalian = kembalian; }
    public String getMetodeBayar() { return metodeBayar; }
    public void setMetodeBayar(String metodeBayar) { this.metodeBayar = metodeBayar; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Object getNoPolisi() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
