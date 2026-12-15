package com.mycompany.smartmusical.model;

/**
 * Class AlatMusik merupakan class induk
 * yang menjadi dasar berbagai jenis alat musik.
 *
 * Class ini menyimpan informasi umum alat musik.
 *
 * @author SmartMusical
 */

public abstract class AlatMusik implements java.io.Serializable {

    private static final long serialVersionUID = 1L;
    private String nama;
    private double harga;
    private int tahunProduksi;
    private static int totalAlatMusik = 0;
    private String deskripsi;

    public AlatMusik(String nama, double harga, int tahunProduksi) {
        setNama(nama);
        setHarga(harga);
        setTahunProduksi(tahunProduksi);
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Nama alat musik tidak boleh kosong.");
            return;
        }

        this.nama = nama.trim();
    }

    public double getHarga() {
        return this.harga;
    }

    public void setHarga(double harga) {
        if (harga <= 0) {
            System.out.println("Harga harus lebih dari 0.");
            return;
        }

        this.harga = harga;
    }

    public int getTahunProduksi() {
        return this.tahunProduksi;
    }

    public void setTahunProduksi(int tahunProduksi) {
        if (tahunProduksi < 1900 || tahunProduksi > 2026) {
            System.out.println("Tahun produksi harus antara 1900 sampai 2026.");
            return;
        }
        this.tahunProduksi = tahunProduksi;
    }

    public static void tambahTotalAlatMusik() {
        totalAlatMusik++;
    }

    public static int getTotalAlatMusik() {
        return totalAlatMusik;
    }

    public static void setTotalAlatMusik(int total) {
        totalAlatMusik = total;
    }
    
    public String getDeskripsi() {
        return deskripsi;
    }

    public void tampilkanInfo() {
        System.out.printf("Nama: %-18s | Harga: Rp%,.0f | Tahun: %d%n", this.nama, this.harga, this.tahunProduksi);
    }
    public abstract void tampilkanKarakteristik();
}