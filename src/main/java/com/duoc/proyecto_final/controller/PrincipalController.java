package com.duoc.proyecto_final.controller;

import com.duoc.proyecto_final.Main;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import java.io.IOException;

public class PrincipalController {

    private static final String CLASE_ACTIVO = "boton-menu-activo";

    @FXML
    private Button btnInscripciones;

    @FXML
    private void initialize() {
        marcarActivo(btnInscripciones);
    }

    @FXML
    private void mostrarInscripciones() {
        try {
            Main.mostrarInscripciones();
            marcarActivo(btnInscripciones);
        } catch (IOException e) {
            mostrarError("No se pudo abrir la vista de inscripciones.");
        }
    }

    private void marcarActivo(Button boton) {
        btnInscripciones.getStyleClass().remove(CLASE_ACTIVO);
        boton.getStyleClass().add(CLASE_ACTIVO);
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
