package carwash.model;

public class DetailTransaksi {
    private int idDetail;
    private int idTransaksi;
    private int idPaket;
    private String namaPaket;   // untuk tampilan
    private int jumlah;
    private double hargaSatuan;
    private double subtotal;

    public DetailTransaksi() { }

    public DetailTransaksi(int idPaket, String namaPaket, int jumlah, double hargaSatuan) {
        this.idPaket = idPaket;
        this.namaPaket = namaPaket;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
        this.subtotal = jumlah * hargaSatuan;
    }

    public int getIdDetail() { return idDetail; }
    public void setIdDetail(int idDetail) { this.idDetail = idDetail; }
    public int getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(int idTransaksi) { this.idTransaksi = idTransaksi; }
    public int getIdPaket() { return idPaket; }
    public void setIdPaket(int idPaket) { this.idPaket = idPaket; }
    public String getNamaPaket() { return namaPaket; }
    public void setNamaPaket(String namaPaket) { this.namaPaket = namaPaket; }
    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; this.subtotal = jumlah * hargaSatuan; }
    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double hargaSatuan) { this.hargaSatuan = hargaSatuan; this.subtotal = jumlah * hargaSatuan; }
    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
}
