package com.mycompany.smartmusical.controller;

/**
 * Mengatur proses autentikasi pengguna pada halaman login SmartMusical
 * serta menghubungkan interaksi pengguna dengan proses login aplikasi.
 */

import java.util.function.Consumer;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    private static final String USERNAME_ADMIN = "admin";
    private static final String PASSWORD_ADMIN = "12345";
    private static final String STYLE_BUTTON_NORMAL = "-fx-background-color: #1e3a5f; " + "-fx-text-fill: white;";
    private static final String STYLE_BUTTON_HOVER = "-fx-background-color: #315b8c; " + "-fx-text-fill: white;";
    private static final String STYLE_INFO = "-fx-font-size: 12px; " + "-fx-text-fill: #555555;";
    private static final String STYLE_ERROR = "-fx-font-size: 12px; " + "-fx-text-fill: #dc2626;";

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Button resetButton;

    @FXML
    private Label statusLabel;

    private Consumer<String> onLoginSuccess;

    @FXML
    public void initialize() {

        loginButton.setOnMouseEntered(event -> loginButton.setStyle(STYLE_BUTTON_HOVER));

        loginButton.setOnMouseExited(event -> loginButton.setStyle(STYLE_BUTTON_NORMAL));
    }

    public void setOnLoginSuccess(Consumer<String> callback) {
        this.onLoginSuccess = callback;
    }

    @FXML
    private void handleLogin() {

        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    "Username dan password harus diisi."
            );

            statusLabel.setText("Lengkapi username dan password.");
            statusLabel.setStyle(STYLE_ERROR);
            return;
        }

        if (username.equals(USERNAME_ADMIN)
                && password.equals(PASSWORD_ADMIN)) {

            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Login Berhasil",
                    "Selamat datang di SmartMusical!"
            );

            bersihkanForm();

            if (onLoginSuccess != null) {
                onLoginSuccess.accept(username);
            }

        } else {

            tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Login Gagal",
                    "Username atau password salah."
            );

            statusLabel.setText("Periksa kembali kredensial login.");
            statusLabel.setStyle(STYLE_ERROR);
        }
    }

    @FXML
    private void handleReset() {
        bersihkanForm();
        statusLabel.setText("Form login berhasil dibersihkan.");
        statusLabel.setStyle(STYLE_INFO);
    }

    public void handleShortcutReset() {
        bersihkanForm();
        statusLabel.setText("Shortcut ESC ditekan. Form direset.");
        statusLabel.setStyle(STYLE_INFO);
    }

    private void bersihkanForm() {
        usernameField.clear();
        passwordField.clear();
    }

    private void tampilkanAlert(
            Alert.AlertType tipe,
            String judul,
            String pesan) {

        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
