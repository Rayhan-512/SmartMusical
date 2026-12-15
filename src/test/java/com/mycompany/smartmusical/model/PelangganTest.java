package com.mycompany.smartmusical.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PelangganTest {

    @Test
    public void testConstructor() {
        Pelanggan pelanggan = new Pelanggan("P001", "Andi");

        assertEquals("P001", pelanggan.getId());
        assertEquals("Andi", pelanggan.getNama());
    }

    @Test
    public void testSetId() {
        Pelanggan pelanggan = new Pelanggan("P001", "Andi");

        pelanggan.setId(" P002 ");

        assertEquals("P002", pelanggan.getId());
    }

    @Test
    public void testSetNama() {
        Pelanggan pelanggan = new Pelanggan("P001", "Andi");

        pelanggan.setNama(" Budi ");

        assertEquals("Budi", pelanggan.getNama());
    }

    @Test
    public void testIdTidakBolehKosong() {
        Pelanggan pelanggan = new Pelanggan("P001", "Andi");

        pelanggan.setId("");

        assertEquals("P001", pelanggan.getId());
    }

    @Test
    public void testNamaTidakBolehKosong() {
        Pelanggan pelanggan = new Pelanggan("P001", "Andi");

        pelanggan.setNama("");

        assertEquals("Andi", pelanggan.getNama());
    }
}
