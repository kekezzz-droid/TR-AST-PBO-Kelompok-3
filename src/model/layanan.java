package model;

public class layanan {
    private int idPktLyn;
    private String namaPaketLayanan;
    private int estimasi;
    private String deskripsi;
    private double harga;

    public int getIdPktLyn() {
        return idPktLyn;
    }

    public void setIdPktLyn(int idPktLyn) {
        this.idPktLyn = idPktLyn;
    }

    public String getNamaPaketLayanan() {
        return namaPaketLayanan;
    }

    public void setNamaPaketLayanan(String namaPaketLayanan) {
        this.namaPaketLayanan = namaPaketLayanan;
    }

    public int getEstimasi() {
        return estimasi;
    }

    public void setEstimasi(int estimasi) {
        this.estimasi = estimasi;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
}