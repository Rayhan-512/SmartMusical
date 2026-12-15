package com.mycompany.smartmusical.model;

/**
 * Merepresentasikan alat musik gitar dalam sistem SmartMusical.
 * Class ini merupakan turunan dari class AlatMusik.
 */

import com.mycompany.smartmusical.model.DapatDirawat;
import com.mycompany.smartmusical.model.DapatDimainkan;
import com.mycompany.smartmusical.model.AlatMusik;

public class Gitar extends AlatMusik implements DapatDimainkan, DapatDirawat {
    private int jumlahSenar;

    public Gitar(String nama, double harga, int tahunProduksi, int jumlahSenar) {
        super(nama, harga, tahunProduksi);
        setJumlahSenar(jumlahSenar);
    }

    public int getJumlahSenar() {
        return this.jumlahSenar;
    }

    public void setJumlahSenar(int jumlahSenar) {
        if (jumlahSenar <= 0) {
            System.out.println("Jumlah senar harus lebih dari 0.");
            return;
        }

        this.jumlahSenar = jumlahSenar;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("Jenis: Gitar | Jumlah Senar: %d%n",this.jumlahSenar);
    }

    @Override
    public void tampilkanKarakteristik() {
        System.out.println("Karakteristik: Gitar menghasilkan suara dengan memetik senarnya.");
    }

    @Override
    public void mainkan() {
        System.out.println("Gitar dimainkan dengan cara dipetik.");
    }

    @Override
    public void caraPerawatan() {System.out.println("Perawatan Gitar: Bersihkan senar dan simpan di tempat kering.");
    }
}