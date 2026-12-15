package com.mycompany.smartmusical.model;

/**
 * Merepresentasikan alat musik piano dalam sistem SmartMusical.
 * Class ini merupakan turunan dari class AlatMusik.
 */

import com.mycompany.smartmusical.model.DapatDirawat;
import com.mycompany.smartmusical.model.DapatDimainkan;
import com.mycompany.smartmusical.model.AlatMusik;

public class Piano extends AlatMusik implements DapatDimainkan, DapatDirawat {
    private int jumlahTuts;

    public Piano(String nama, double harga, int tahunProduksi, int jumlahTuts) {
        super(nama, harga, tahunProduksi);
        setJumlahTuts(jumlahTuts);
    }

    public int getJumlahTuts() {
        return this.jumlahTuts;
    }

    public void setJumlahTuts(int jumlahTuts) {
        if (jumlahTuts <= 0) {
            System.out.println("Jumlah tuts harus lebih dari 0.");
            return;
        }

        this.jumlahTuts = jumlahTuts;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("Jenis: Piano | Jumlah Tuts: %d%n", this.jumlahTuts);
    }

    @Override
    public void tampilkanKarakteristik() {
        System.out.println("Karakteristik: Piano menghasilkan nada saat tuts ditekan.");
    }

    @Override
    public void mainkan() {
        System.out.println("Piano dimainkan dengan cara menekan tuts.");
    }

    @Override
    public void caraPerawatan() {
        System.out.println("Perawatan Piano: Jaga kebersihan tuts dan hindari tempat lembap.");
    }
}