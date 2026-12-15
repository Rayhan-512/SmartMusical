package com.mycompany.smartmusical;

/**
 * Merupakan titik awal eksekusi aplikasi SmartMusical.
 * Class ini bertanggung jawab untuk menjalankan aplikasi JavaFX
 * dan menampilkan tampilan awal aplikasi.
 */

import com.mycompany.smartmusical.view.DashboardPage;
import com.mycompany.smartmusical.model.SmartMusical;
import com.mycompany.smartmusical.controller.LoginController;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Launcher extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        SmartMusical sistem = new SmartMusical();

        boolean berhasilMuat = sistem.muatDataDariFile();

        if (!berhasilMuat) {
            sistem.siapkanDataAwal();
        }

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/mycompany/smartmusical/view/LoginView.fxml"
                )
        );

        Parent root = loader.load();

        LoginController controller = loader.getController();

        controller.setOnLoginSuccess(username -> {
            stage.setTitle("SmartMusical - Dashboard");
            stage.setScene(DashboardPage.create(stage, sistem));
        });

        Scene loginScene = new Scene(root);

        stage.setTitle("SmartMusical - Login");
        stage.setScene(loginScene);

        stage.setMinWidth(550);
        stage.setMinHeight(400);

        stage.setResizable(true);
        stage.centerOnScreen();

        stage.setOnCloseRequest(event -> {
            sistem.simpanDataKeFile();
        });

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}