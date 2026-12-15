package com.mycompany.smartmusical.view;

/**
 * Menyediakan bantuan untuk menampilkan dialog atau pesan kepada pengguna
 * dalam aplikasi SmartMusical.
 */

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;

public class DialogHelper {

    public static Optional<String> mintaInputTeks(
            String judul,
            String pesan,
            String nilaiAwal) {

        TextInputDialog dialog =
                new TextInputDialog(nilaiAwal);

        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);

        return dialog.showAndWait();
    }

    public static void tampilkanPeringatan(
            String judul,
            String pesan) {

        Alert alert =
                new Alert(Alert.AlertType.WARNING);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}