/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

/**
 *
 * @author juanm
 */
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {
    
    @FXML
    private TextField userField;
    
    @FXML
    private PasswordField passField;
    
    @FXML
    private CheckBox rememberCheck;
    
    @FXML
    private Hyperlink forgotLink;
    
    @FXML
    private Button loginButton;
    
    @FXML
    private Hyperlink registerLink;
    
    /**
     * Inicializa el controlador después de que se haya cargado el FXML
     */
    @FXML
    public void initialize() {
        // Aquí puedes agregar lógica de inicialización si es necesaria
        System.out.println("Login view initialized");
    }
    
    /**
     * Maneja el evento de click en el botón Iniciar Sesión
     */
    @FXML
    private void handleLogin(ActionEvent event) {
        String usuario = userField.getText();
        String contraseña = passField.getText();
        boolean recordar = rememberCheck.isSelected();
        
        // Validaciones básicas
        if (usuario.isEmpty() || contraseña.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Campos vacíos", 
                     "Por favor, ingresa usuario y contraseña.");
            return;
        }
        
        // Aquí iría la lógica de autenticación
        System.out.println("Usuario: " + usuario);
        System.out.println("Contraseña: " + contraseña);
        System.out.println("Recordar: " + recordar);
        
        // Ejemplo de login exitoso
        showAlert(Alert.AlertType.INFORMATION, "Login Exitoso", 
                 "Bienvenido, " + usuario + "!");
    }
    
    /**
     * Maneja el evento de click en "¿Olvidaste tu contraseña?"
     */
    @FXML
    private void handleForgotPassword(ActionEvent event) {
        System.out.println("Recuperar contraseña");
        showAlert(Alert.AlertType.INFORMATION, "Recuperar Contraseña", 
                 "Se enviará un correo de recuperación.");
    }
    
    /**
     * Maneja el evento de click en "Regístrate aquí"
     */
    @FXML
    private void handleRegister(ActionEvent event) {
        System.out.println("Ir a registro");
        showAlert(Alert.AlertType.INFORMATION, "Registro", 
                 "Redirigiendo a la página de registro...");
    }
    
    /**
     * Muestra un diálogo de alerta
     */
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Limpia los campos del formulario
     */
    public void clearFields() {
        userField.clear();
        passField.clear();
        rememberCheck.setSelected(false);
    }
}
