package carwash.model;

public class Pelanggan {
    private int idPelanggan;
    private String nama;
    private String noHp;
    private String platNomor;
    private String jenisKendaraan;

    public Pelanggan() { }

    public Pelanggan(int idPelanggan, String nama, String noHp, String platNomor, String jenisKendaraan) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.noHp = noHp;
        this.platNomor = platNomor;
        this.jenisKendaraan = jenisKendaraan;
    }

    public int getIdPelanggan() { return idPelanggan; }
    public void setIdPelanggan(int idPelanggan) { this.idPelanggan = idPelanggan; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
    public String getPlatNomor() { return platNomor; }
    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }
    public String getJenisKendaraan() { return jenisKendaraan; }
    public void setJenisKendaraan(String jenisKendaraan) { this.jenisKendaraan = jenisKendaraan; }

    @Override
    public String toString() { return nama + " - " + platNomor; }
}
