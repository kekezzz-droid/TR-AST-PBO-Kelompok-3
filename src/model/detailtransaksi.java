package model;

public class detailtransaksi {
    private int idDetailTR;
    private int idTransaksi;
    private int idPktLyn;
    private String namaPaket;
    private int jumlahPaket;
    private double subtotal;

    public int getIdDetailTR() {
        return idDetailTR;
    }

    public void setIdDetailTR(int idDetailTR) {
        this.idDetailTR = idDetailTR;
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public int getIdPktLyn() {
        return idPktLyn;
    }

    public void setIdPktLyn(int idPktLyn) {
        this.idPktLyn = idPktLyn;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public int getJumlahPaket() {
        return jumlahPaket;
    }

    public void setJumlahPaket(int jumlahPaket) {
        this.jumlahPaket = jumlahPaket;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}