package com.duoc.proyecto_final.controller;

import com.duoc.proyecto_final.Main;
import com.duoc.proyecto_final.exception.DataAccessException;
import com.duoc.proyecto_final.exception.ReglaNegocioException;
import com.duoc.proyecto_final.exception.ValidacionException;
import com.duoc.proyecto_final.model.ClaseGrupal;
import com.duoc.proyecto_final.model.Inscripcion;
import com.duoc.proyecto_final.model.Musculacion;
import com.duoc.proyecto_final.model.Personalizado;
import com.duoc.proyecto_final.model.Cliente;
import com.duoc.proyecto_final.repository.InscripcionRepository;
import com.duoc.proyecto_final.repository.ClienteRepository;
import com.duoc.proyecto_final.validacion.Validador;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class FormularioInscripcionController {

    private static final String[] TIPOS = {Musculacion.TIPO, ClaseGrupal.TIPO, Personalizado.TIPO};

    @FXML
    private Label lblTitulo;
    @FXML
    private ComboBox<Cliente> cmbCliente;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtNombreCliente;
    @FXML
    private Button btnRegistrarCliente;
    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtMeses;
    @FXML
    private ComboBox<String> cmbEstado;
    @FXML
    private ComboBox<String> cmbHorario;
    @FXML
    private TextField txtDias;
    @FXML
    private ComboBox<String> cmbDisciplina;
    @FXML
    private TextField txtClases;
    @FXML
    private ComboBox<String> cmbNivel;
    @FXML
    private TextField txtSesiones;
    @FXML
    private Label lblError;
    @FXML
    private Button btnCancelar;
    @FXML
    private Button btnGuardar;

    private final InscripcionRepository inscripcionRepository = Main.getInscripcionRepository();
    private final ClienteRepository clienteRepository = Main.getClienteRepository();
    private Inscripcion inscripcionEditada;

    @FXML
    private void initialize() {
        cmbTipo.getItems().addAll(TIPOS);
        cmbEstado.getItems().addAll(Inscripcion.ESTADOS);
        cmbEstado.setValue(Inscripcion.ESTADOS[0]);
        cmbEstado.setDisable(true);
        cmbHorario.getItems().addAll(Musculacion.HORARIOS);
        cmbDisciplina.getItems().addAll(ClaseGrupal.DISCIPLINAS);
        cmbNivel.getItems().addAll(Personalizado.NIVELES);
        cmbTipo.valueProperty().addListener((obs, anterior, nuevo) -> habilitarCamposTipo(nuevo));
        habilitarCamposTipo(null);
        cargarClientes();
    }

    public void setInscripcion(Inscripcion inscripcion) {
        inscripcionEditada = inscripcion;
        lblTitulo.setText("Editar inscripción " + inscripcion.getCodigo());
        seleccionarCliente(inscripcion.getCliente());
        cmbTipo.setValue(inscripcion.getTipo());
        cmbTipo.setDisable(true);
        txtCodigo.setText(inscripcion.getCodigo());
        txtCodigo.setDisable(true);
        txtMeses.setText(String.valueOf(inscripcion.getMeses()));
        cmbEstado.setValue(inscripcion.getEstado());
        cmbEstado.setDisable(false);

        if (inscripcion instanceof Musculacion) {
            Musculacion musculacion = (Musculacion) inscripcion;
            cmbHorario.setValue(musculacion.getHorario());
            txtDias.setText(String.valueOf(musculacion.getDiasSemana()));
        } else if (inscripcion instanceof ClaseGrupal) {
            ClaseGrupal claseGrupal = (ClaseGrupal) inscripcion;
            cmbDisciplina.setValue(claseGrupal.getDisciplina());
            txtClases.setText(String.valueOf(claseGrupal.getClasesSemana()));
        } else if (inscripcion instanceof Personalizado) {
            Personalizado personalizado = (Personalizado) inscripcion;
            cmbNivel.setValue(personalizado.getNivel());
            txtSesiones.setText(String.valueOf(personalizado.getSesionesSemana()));
        }
    }

    @FXML
    private void registrarCliente() {
        try {
            String rut = Validador.validarFormato(txtRut.getText(), Validador.FORMATO_RUT, "RUT", "12345678-9").toUpperCase();
            String nombre = Validador.validarLargo(txtNombreCliente.getText(), "Nombre completo", Validador.LARGO_MAXIMO_NOMBRE);
            String telefono = Validador.validarFormato(txtTelefono.getText(), Validador.FORMATO_TELEFONO, "Teléfono", "912345678");
            Cliente cliente = clienteRepository.registrar(new Cliente(rut, nombre, telefono));
            cmbCliente.getItems().add(cliente);
            cmbCliente.setValue(cliente);
            txtRut.clear();
            txtNombreCliente.clear();
            txtTelefono.clear();
            limpiarError();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente registrado", "El cliente " + cliente.getNombre() + " quedó registrado y seleccionado.");
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (ReglaNegocioException e) {
            mostrarError(e.getMessage());
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    @FXML
    private void guardar() {
        try {
            Inscripcion inscripcion = crearInscripcion();
            if (inscripcionEditada == null) {
                inscripcionRepository.registrar(inscripcion);
            } else {
                inscripcionRepository.actualizar(inscripcion);
            }
            Main.mostrarInscripciones();
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (ReglaNegocioException e) {
            mostrarError(e.getMessage());
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo volver a la vista principal.");
        }
    }

    @FXML
    private void cancelar() {
        try {
            Main.mostrarInscripciones();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo volver a la vista principal.");
        }
    }

    private Inscripcion crearInscripcion() throws ValidacionException {
        Cliente cliente = cmbCliente.getValue();
        if (cliente == null) {
            throw new ValidacionException("Selecciona un cliente registrado o registra uno nuevo.");
        }
        String tipo = Validador.validarOpcion(cmbTipo.getValue(), TIPOS, "Tipo");
        int meses = Validador.validarRango(txtMeses.getText(), "Meses contratados", Inscripcion.MESES_MINIMO, Inscripcion.MESES_MAXIMO);
        String estado = Validador.validarOpcion(cmbEstado.getValue(), Inscripcion.ESTADOS, "Estado");

        switch (tipo) {
            case Musculacion.TIPO:
                String codigoMusculacion = Validador.validarCodigo(txtCodigo.getText(), Musculacion.PREFIJO);
                String horario = Validador.validarOpcion(cmbHorario.getValue(), Musculacion.HORARIOS, "Horario");
                int dias = Validador.validarRango(txtDias.getText(), "Días por semana", Musculacion.DIAS_MINIMO, Musculacion.DIAS_MAXIMO);
                return new Musculacion(codigoMusculacion, cliente, meses, estado, horario, dias);
            case ClaseGrupal.TIPO:
                String codigoClase = Validador.validarCodigo(txtCodigo.getText(), ClaseGrupal.PREFIJO);
                String disciplina = Validador.validarOpcion(cmbDisciplina.getValue(), ClaseGrupal.DISCIPLINAS, "Disciplina");
                int clases = Validador.validarRango(txtClases.getText(), "Clases por semana", ClaseGrupal.CLASES_MINIMO, ClaseGrupal.CLASES_MAXIMO);
                return new ClaseGrupal(codigoClase, cliente, meses, estado, disciplina, clases);
            default:
                String codigoPersonalizado = Validador.validarCodigo(txtCodigo.getText(), Personalizado.PREFIJO);
                String nivel = Validador.validarOpcion(cmbNivel.getValue(), Personalizado.NIVELES, "Nivel");
                int sesiones = Validador.validarRango(txtSesiones.getText(), "Sesiones por semana", Personalizado.SESIONES_MINIMO, Personalizado.SESIONES_MAXIMO);
                return new Personalizado(codigoPersonalizado, cliente, meses, estado, nivel, sesiones);
        }
    }

    private void habilitarCamposTipo(String tipo) {
        boolean esMusculacion = Musculacion.TIPO.equals(tipo);
        boolean esClaseGrupal = ClaseGrupal.TIPO.equals(tipo);
        boolean esPersonalizado = Personalizado.TIPO.equals(tipo);

        cmbHorario.setDisable(!esMusculacion);
        txtDias.setDisable(!esMusculacion);
        cmbDisciplina.setDisable(!esClaseGrupal);
        txtClases.setDisable(!esClaseGrupal);
        cmbNivel.setDisable(!esPersonalizado);
        txtSesiones.setDisable(!esPersonalizado);

        if (esMusculacion) {
            txtCodigo.setPromptText(Musculacion.PREFIJO + "-0001");
        } else if (esClaseGrupal) {
            txtCodigo.setPromptText(ClaseGrupal.PREFIJO + "-0001");
        } else if (esPersonalizado) {
            txtCodigo.setPromptText(Personalizado.PREFIJO + "-0001");
        }
    }

    private void seleccionarCliente(Cliente cliente) {
        for (Cliente opcion : cmbCliente.getItems()) {
            if (opcion.getIdCliente() == cliente.getIdCliente()) {
                cmbCliente.setValue(opcion);
                return;
            }
        }
    }

    private void cargarClientes() {
        try {
            cmbCliente.getItems().setAll(clienteRepository.listar());
        } catch (DataAccessException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        lblError.setText(mensaje);
    }

    private void limpiarError() {
        lblError.setText("");
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
