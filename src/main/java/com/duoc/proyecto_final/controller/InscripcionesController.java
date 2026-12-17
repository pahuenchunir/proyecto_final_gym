package com.duoc.proyecto_final.controller;

import com.duoc.proyecto_final.Main;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.model.Inscripcion;
import com.duoc.proyecto_final.repository.InscripcionRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;

public class InscripcionesController {

    @FXML
    private TextField txtBuscar;
    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnEliminar;
    @FXML
    private TableView<Inscripcion> tablaInscripciones;
    @FXML
    private TableColumn<Inscripcion, String> colCodigo;
    @FXML
    private TableColumn<Inscripcion, String> colTipo;
    @FXML
    private TableColumn<Inscripcion, String> colRutCliente;
    @FXML
    private TableColumn<Inscripcion, String> colNombreCliente;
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
    private final FilteredList<Inscripcion> datosFiltrados = new FilteredList<>(datos);

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colRutCliente.setCellValueFactory(new PropertyValueFactory<>("rutCliente"));
        colNombreCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
        colMeses.setCellValueFactory(new PropertyValueFactory<>("meses"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colMensualidad.setCellValueFactory(new PropertyValueFactory<>("mensualidad"));
        colHorasEntrenador.setCellValueFactory(new PropertyValueFactory<>("horasEntrenador"));
        tablaInscripciones.setItems(datosFiltrados);
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> aplicarFiltro());
        cargarInscripciones();
    }

    @FXML
    private void agregarInscripcion() {
        try {
            Main.mostrarFormularioInscripcion();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario.");
        }
    }

    @FXML
    private void editarInscripcion() {
        Inscripcion seleccionada = tablaInscripciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona en la tabla la inscripción que quieres editar.");
            return;
        }
        try {
            Main.mostrarFormularioInscripcion(seleccionada);
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario.");
        }
    }

    @FXML
    private void eliminarInscripcion() {
        Inscripcion seleccionada = tablaInscripciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona en la tabla la inscripción que quieres eliminar.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar la inscripción " + seleccionada.getCodigo() + "?");
        confirmacion.setContentText("Cliente: " + seleccionada.getNombreCliente() + "\nTipo: " + seleccionada.getTipo()
                + "\nEsta acción no se puede deshacer.");
        confirmacion.showAndWait();
        if (confirmacion.getResult() != ButtonType.OK) {
            return;
        }
        try {
            inscripcionRepository.eliminar(seleccionada);
            datos.remove(seleccionada);
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    private void cargarInscripciones() {
        try {
            datos.setAll(inscripcionRepository.listar());
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    private void aplicarFiltro() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        datosFiltrados.setPredicate(inscripcion -> coincideBusqueda(inscripcion, texto));
    }

    private boolean coincideBusqueda(Inscripcion inscripcion, String texto) {
        if (texto.isEmpty()) {
            return true;
        }
        return inscripcion.getCodigo().toLowerCase().contains(texto)
                || inscripcion.getRutCliente().toLowerCase().contains(texto)
                || inscripcion.getNombreCliente().toLowerCase().contains(texto);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
