package com.araya.reyes.supermaxchord;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class InstrumentosApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(InstrumentosApplication.class.getResource("instrumentos-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 840, 680);

        stage.setTitle("SuperMax Chord — Sistema de Gestión e Inventario de Instrumentos Musicales");
        stage.setMinWidth(820);
        stage.setMinHeight(650);
        stage.setScene(scene);
        stage.show();
    }
}