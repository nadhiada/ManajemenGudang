package model;

public class Produk {
    private String kodeProduk;
    private String namaProduk;
    private int stok;

    public Produk(String kodeProduk, String namaProduk, int stok) {
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.stok = stok;
    }

    // Getter & Setter
    public String getKodeProduk() {
        return kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public String toString() {
        return String.format("Kode: %s | Nama: %s | Stok: %d", kodeProduk, namaProduk, stok);
    }
}
