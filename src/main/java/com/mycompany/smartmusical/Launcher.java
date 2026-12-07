package com.mycompany.smartmusical;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Launcher extends Application {

    @Override
    public void start(Stage stage) {

        SmartMusical sistem = new SmartMusical();

        boolean berhasilMuat = sistem.muatDataDariFile();

        if (!berhasilMuat) {
            sistem.siapkanDataAwal();
        }

        Scene loginScene = LoginPage.create(stage, sistem);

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