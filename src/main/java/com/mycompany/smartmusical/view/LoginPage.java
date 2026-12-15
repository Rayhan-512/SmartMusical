package com.mycompany.smartmusical.view;

/**
 * Menyediakan tampilan halaman login aplikasi SmartMusical
 * sebagai antarmuka bagi pengguna untuk masuk ke dalam sistem.
 */

import com.mycompany.smartmusical.model.SmartMusical;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginPage {
        public static Scene create(Stage stage, SmartMusical sistem) {
        Label title = new Label("SmartMusical");
        title.setStyle("-fx-font-size: 30px;" + "-fx-font-weight: bold;" +"-fx-text-fill: #1e3a5f;");
        Label subtitle = new Label("Sistem Manajemen Peminjaman Alat Musik");
        Label usernameLabel = new Label("Username");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Masukkan username");

        Label passwordLabel = new Label("Password");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Masukkan password");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(15);
        form.setAlignment(Pos.CENTER);

        form.add(usernameLabel, 0, 0);
        form.add(usernameField, 1, 0);
        form.add(passwordLabel, 0, 1);
        form.add(passwordField, 1, 1);

        usernameField.setPrefWidth(230);
        passwordField.setPrefWidth(230);

        Button loginButton = new Button("Login");
        Button resetButton = new Button("Reset");

        loginButton.setPrefWidth(110);
        resetButton.setPrefWidth(110);

        loginButton.setStyle("-fx-background-color: #1e3a5f;" + "-fx-text-fill: white;");

        resetButton.setStyle("-fx-background-color: #dddddd;");

        HBox buttons = new HBox(15);
        buttons.setAlignment(Pos.CENTER);
        buttons.getChildren().addAll(loginButton, resetButton);

        resetButton.setOnAction(event -> {
            usernameField.clear();
            passwordField.clear();
        });

        loginButton.setOnAction(event -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Peringatan");
                alert.setHeaderText(null);
                alert.setContentText("Username dan password harus diisi!");
                alert.showAndWait();

            } else if (
                username.equals("admin") &&
                password.equals("12345")
            ) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Login Berhasil");
                alert.setHeaderText(null);
                alert.setContentText("Selamat datang di SmartMusical!");
                alert.showAndWait();
                stage.setTitle("SmartMusical - Dashboard");
                stage.setScene(DashboardPage.create(stage, sistem));

            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Login Gagal");
                alert.setHeaderText(null);
                alert.setContentText("Username atau password salah!");
                alert.showAndWait();
            }
        });

        VBox content = new VBox(20, title, subtitle, form, buttons);

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(35));
        content.setStyle("-fx-background-color: white;" +"-fx-background-radius: 12;");

        BorderPane root = new BorderPane();
        root.setCenter(content);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #eaf0f6;");

        return new Scene(root, 650, 450);
    }
}