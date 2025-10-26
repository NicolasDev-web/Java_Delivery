package com.delivery;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Carrega o FXML da tela principal
        // O caminho "fxml/MainView.fxml" é relativo à pasta 'resources'
        URL fxmlLocation = getClass().getResource("/com/delivery/fxml/MainView.fxml");
        if (fxmlLocation == null) {
            System.err.println("Não foi possível encontrar o FXML. Verifique o caminho.");
            return;
        }

        Parent root = FXMLLoader.load(fxmlLocation);

        // Configura a cena e o palco (Stage)
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Sistema de Delivery");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}