package model;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;

public class Gudang {
    private String namaGudang;
    private ArrayList<Produk> daftarProduk;
    private static final String FILE_PATH = "data_produk.csv"; // nama file penyimpanan

    public Gudang(String namaGudang) {
        this.namaGudang = namaGudang;
        this.daftarProduk = new ArrayList<>();
        muatDariFile(); // otomatis muat data pas program dijalankan
    }

    public String getNama() {
        return namaGudang;
    }

    public ArrayList<Produk> getDaftarProduk() {
        return daftarProduk;
    }

    // Tambah produk
    public void tambahProduk(Produk p) {
        daftarProduk.add(p);
        System.out.println("✅ Produk berhasil ditambahkan: " + p.getNamaProduk());
        simpanKeFile();
    }

    // Ambil produk berdasarkan kode
    public Produk ambilProduk(String kode) {
        for (Produk p : daftarProduk) {
            if (p.getKodeProduk().equalsIgnoreCase(kode)) {
                return p;
            }
        }
        return null;
    }

    // Hapus produk
    public void hapusProduk(String kode) {
        Produk p = ambilProduk(kode);
        if (p != null) {
            daftarProduk.remove(p);
            System.out.println("🗑️ Produk " + kode + " berhasil dihapus!");
            simpanKeFile();
        } else {
            System.out.println("⚠️ Produk tidak ditemukan!");
        }
    }

    // Tampilkan semua produk dalam bentuk tabel rapi
    public void tampilkanProduk() {
        if (daftarProduk.isEmpty()) {
            System.out.println("📦 Tidak ada produk di gudang.");
            return;
        }

        System.out.println("-------------------------------------------");
        System.out.printf("| %-10s | %-20s | %-8s |%n", "Kode", "Nama Produk", "Stok");
        System.out.println("-------------------------------------------");
        for (Produk p : daftarProduk) {
            System.out.printf("| %-10s | %-20s | %-8d |%n",
                    p.getKodeProduk(), p.getNamaProduk(), p.getStok());
        }
        System.out.println("-------------------------------------------");
    }

    // Cari produk berdasarkan nama (partial match)
    public Produk cariProdukByNama(String nama) {
        for (Produk p : daftarProduk) {
            if (p.getNamaProduk().toLowerCase().contains(nama.toLowerCase())) {
                return p;
            }
        }
        return null;
    }

    // Hitung total produk & stok
    public int getJumlahProduk() {
        return daftarProduk.size();
    }

    public int getTotalStok() {
        int total = 0;
        for (Produk p : daftarProduk) total += p.getStok();
        return total;
    }

    // Urutkan berdasarkan stok
    public void urutkanBerdasarkanStok() {
        daftarProduk.sort(Comparator.comparingInt(Produk::getStok).reversed());
        System.out.println("📊 Produk telah diurutkan berdasarkan stok (terbanyak → tersedikit).");
        simpanKeFile();
    }

    // ======== FITUR BARU: SIMPAN & MUAT DATA DARI FILE ========

    // Simpan semua produk ke file CSV
    private void simpanKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Produk p : daftarProduk) {
                writer.write(p.getKodeProduk() + "," + p.getNamaProduk() + "," + p.getStok());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("❌ Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Muat data dari file CSV ke daftar produk
    private void muatDariFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return; // kalau file belum ada, lewati

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    String kode = data[0];
                    String nama = data[1];
                    int stok = Integer.parseInt(data[2]);
                    daftarProduk.add(new Produk(kode, nama, stok));
                }
            }
            System.out.println("📁 Data produk berhasil dimuat dari file (" + daftarProduk.size() + " item).");
        } catch (IOException e) {
            System.out.println("⚠️ Gagal memuat data: " + e.getMessage());
        }
    }
}
