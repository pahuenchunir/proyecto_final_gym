package com.duoc.proyecto_final.controller;

import com.duoc.proyecto_final.Main;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.exception.ReglaNegocioException;
import com.duoc.proyecto_final.model.Cliente;
import com.duoc.proyecto_final.repository.ClienteRepository;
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

public class ClientesController {

    @FXML
    private TextField txtBuscar;
    @FXML
    private TableView<Cliente> tablaClientes;
    @FXML
    private TableColumn<Cliente, String> colRut;
    @FXML
    private TableColumn<Cliente, String> colNombre;
    @FXML
    private TableColumn<Cliente, String> colTelefono;
    @FXML
    private TableColumn<Cliente, Integer> colCantidadInscripciones;
    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnCrearInscripcion;

    private final ClienteRepository clienteRepository = Main.getClienteRepository();
    private final ObservableList<Cliente> datos = FXCollections.observableArrayList();
    private final FilteredList<Cliente> datosFiltrados = new FilteredList<>(datos);

    @FXML
    private void initialize() {
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colCantidadInscripciones.setCellValueFactory(new PropertyValueFactory<>("cantidadInscripciones"));
        tablaClientes.setItems(datosFiltrados);
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> aplicarFiltro());
        cargarClientes();
    }

    @FXML
    private void agregarCliente() {
        try {
            Main.mostrarFormularioCliente();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario de cliente.");
        }
    }

    @FXML
    private void editarCliente() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona en la tabla el cliente que quieres editar.");
            return;
        }
        try {
            Main.mostrarFormularioCliente(seleccionado);
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario de cliente.");
        }
    }

    @FXML
    private void eliminarCliente() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona en la tabla el cliente que quieres eliminar.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar al cliente " + seleccionado.getNombre() + "?");
        confirmacion.setContentText("RUT: " + seleccionado.getRut() + "\nEsta acción no se puede deshacer.");
        confirmacion.showAndWait();
        if (confirmacion.getResult() != ButtonType.OK) {
            return;
        }
        try {
            clienteRepository.eliminar(seleccionado);
            datos.remove(seleccionado);
        } catch (ReglaNegocioException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "No se puede eliminar", e.getMessage());
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    @FXML
    private void crearInscripcion() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Selecciona en la tabla el cliente al que quieres crearle una inscripción.");
            return;
        }
        try {
            Main.mostrarFormularioInscripcion(seleccionado);
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario de inscripción.");
        }
    }

    private void cargarClientes() {
        try {
            datos.setAll(clienteRepository.listar());
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    private void aplicarFiltro() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        datosFiltrados.setPredicate(cliente -> coincideBusqueda(cliente, texto));
    }

    private boolean coincideBusqueda(Cliente cliente, String texto) {
        if (texto.isEmpty()) {
            return true;
        }
        return cliente.getRut().toLowerCase().contains(texto)
                || cliente.getNombre().toLowerCase().contains(texto);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
