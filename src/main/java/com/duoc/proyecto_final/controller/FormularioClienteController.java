package com.duoc.proyecto_final.controller;

import com.duoc.proyecto_final.Main;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.exception.ReglaNegocioException;
import com.duoc.proyecto_final.exception.ValidacionException;
import com.duoc.proyecto_final.model.Cliente;
import com.duoc.proyecto_final.repository.ClienteRepository;
import com.duoc.proyecto_final.validacion.Validador;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class FormularioClienteController {

    @FXML
    private Label lblTitulo;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Label lblError;
    @FXML
    private Button btnCancelar;
    @FXML
    private Button btnGuardar;

    private final ClienteRepository clienteRepository = Main.getClienteRepository();
    private Cliente clienteEditado;
    private boolean desdeInscripcion;

    public void setCliente(Cliente cliente) {
        clienteEditado = cliente;
        lblTitulo.setText("Editar cliente " + cliente.getNombre());
        txtRut.setText(cliente.getRut());
        txtRut.setDisable(true);
        txtNombre.setText(cliente.getNombre());
        txtTelefono.setText(cliente.getTelefono());
    }

    public void setDesdeInscripcion() {
        desdeInscripcion = true;
        lblTitulo.setText("Nuevo cliente para la inscripción");
    }

    @FXML
    private void guardar() {
        try {
            String rut = Validador.validarFormato(txtRut.getText(), Validador.FORMATO_RUT, "RUT", "12345678-9").toUpperCase();
            String nombre = Validador.validarLargo(txtNombre.getText(), "Nombre completo", Validador.LARGO_MAXIMO_NOMBRE);
            String telefono = Validador.validarFormato(txtTelefono.getText(), Validador.FORMATO_TELEFONO, "Teléfono", "912345678");
            if (clienteEditado != null) {
                clienteRepository.actualizar(new Cliente(clienteEditado.getIdCliente(), rut, nombre, telefono));
                volver();
            } else if (desdeInscripcion) {
                Cliente nuevo = clienteRepository.registrar(new Cliente(rut, nombre, telefono));
                Main.volverAFormularioInscripcion(nuevo);
            } else {
                clienteRepository.registrar(new Cliente(rut, nombre, telefono));
                volver();
            }
        } catch (ValidacionException e) {
            lblError.setText(e.getMessage());
        } catch (ReglaNegocioException e) {
            lblError.setText(e.getMessage());
        } catch (DataAccessException e) {
            mostrarAlerta("Error de base de datos", e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        if (desdeInscripcion) {
            Main.volverAFormularioInscripcion();
        } else {
            volver();
        }
    }

    private void volver() {
        try {
            Main.mostrarClientes();
        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo volver a la lista de clientes.");
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
