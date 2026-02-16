/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author juanm
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
         try {
            // Cargar el archivo FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/LoginApp.fxml"));
            Parent root = loader.load();
            
            // Crear la escena
            Scene scene = new Scene(root, 1400, 800);
            
            // Configurar el stage
            primaryStage.setTitle("BizkaiKotxe - Login");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false); // Opcional: fijar el tamaño
            primaryStage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error al cargar el archivo FXML");
        }
    }
    
    public static void main(String[] args) {
        launch(args); // Lanza la aplicación JavaFX
    }
}
