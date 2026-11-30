package carwash.model;

import carwash.service.PembayaranService;

public class PaketLayanan {
    private int idPaket;
    private String namaPaket;
    private double harga;
    private String deskripsi;

    public PaketLayanan() { }

    public PaketLayanan(int idPaket, String namaPaket, double harga, String deskripsi) {
        this.idPaket = idPaket;
        this.namaPaket = namaPaket;
        this.harga = harga;
        this.deskripsi = deskripsi;
    }

    public int getIdPaket() { return idPaket; }
    public void setIdPaket(int idPaket) { this.idPaket = idPaket; }
    public String getNamaPaket() { return namaPaket; }
    public void setNamaPaket(String namaPaket) { this.namaPaket = namaPaket; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    @Override
    public String toString() { return namaPaket + " - " + PembayaranService.formatRupiah(harga); }
}
