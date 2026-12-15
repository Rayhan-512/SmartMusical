package com.mycompany.smartmusical.model;

/**
 * Menangani kondisi kesalahan khusus yang berkaitan dengan pengelolaan
 * dan penggunaan data alat musik dalam sistem SmartMusical.
 */

public class AlatMusikException extends Exception {

    public AlatMusikException(String pesan) {
        super(pesan);
    }
}