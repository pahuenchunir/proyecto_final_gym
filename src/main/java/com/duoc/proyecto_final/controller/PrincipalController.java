package com.duoc.proyecto_final.controller;

import com.duoc.proyecto_final.Main;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.model.Inscripcion;
import com.duoc.proyecto_final.repository.InscripcionRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrincipalController {

    @FXML
    private TableView<Inscripcion> tablaInscripciones;
    @FXML
    private TableColumn<Inscripcion, String> colCodigo;
    @FXML
    private TableColumn<Inscripcion, String> colTipo;
    @FXML
    private TableColumn<Inscripcion, String> colRutSocio;
    @FXML
    private TableColumn<Inscripcion, String> colNombreSocio;
    @FXML
    private TableColumn<Inscripcion, String> colDetalle;
    @FXML
    private TableColumn<Inscripcion, Integer> colMeses;
    @FXML
    private TableColumn<Inscripcion, String> colEstado;
    @FXML
    private TableColumn<Inscripcion, Integer> colMensualidad;
    @FXML
    private TableColumn<Inscripcion, Integer> colHorasEntrenador;

    private final InscripcionRepository inscripcionRepository = Main.getInscripcionRepository();
    private final ObservableList<Inscripcion> datos = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colRutSocio.setCellValueFactory(new PropertyValueFactory<>("rutSocio"));
        colNombreSocio.setCellValueFactory(new PropertyValueFactory<>("nombreSocio"));
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
        colMeses.setCellValueFactory(new PropertyValueFactory<>("meses"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colMensualidad.setCellValueFactory(new PropertyValueFactory<>("mensualidad"));
        colHorasEntrenador.setCellValueFactory(new PropertyValueFactory<>("horasEntrenador"));
        tablaInscripciones.setItems(datos);
        cargarInscripciones();
    }

    private void cargarInscripciones() {
        try {
            datos.setAll(inscripcionRepository.listar());
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
