package com.mycompany.smartmusical.model;

/**
 * Class Pelanggan digunakan untuk menyimpan dan mengelola
 * data pelanggan SmartMusical.
 *
 * @author SmartMusical
 */
public class Pelanggan implements java.io.Serializable {

    private static final long serialVersionUID = 1L;
    private String id;
    private String nama;

    /**
     * Membuat objek pelanggan baru.
     *
     * @param id ID pelanggan
     * @param nama nama pelanggan
     */
    public Pelanggan(String id, String nama) {
        setId(id);
        setNama(nama);
    }

    /**
     * Mengambil ID pelanggan.
     *
     * @return ID pelanggan
     */
    public String getId() {
        return this.id;
    }

    /**
     * Mengatur ID pelanggan.
     *
     * @param id ID baru yang akan digunakan
     */
    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("ID pelanggan tidak boleh kosong.");
            return;
        }

        this.id = id.trim();
    }

    /**
     * Mengambil nama pelanggan.
     *
     * @return nama pelanggan
     */
    public String getNama() {
        return this.nama;
    }

    /**
     * Mengatur nama pelanggan.
     *
     * @param nama nama baru yang akan digunakan
     */
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            System.out.println("Nama pelanggan tidak boleh kosong.");
            return;
        }

        this.nama = nama.trim();
    }

    /**
     * Menampilkan informasi pelanggan ke console.
     */
    public void tampilkanInfo() {
        System.out.println("ID   : " + id);
        System.out.println("Nama : " + nama);
    }
}
