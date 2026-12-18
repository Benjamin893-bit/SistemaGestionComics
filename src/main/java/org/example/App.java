package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.config.ConexionDB;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista.inventario.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Sistema de Gestión de Cómics");
        stage.setScene(scene);
        stage.setOnCloseRequest(e -> ConexionDB.cerrarConexion());
        stage.show();
    }
}
