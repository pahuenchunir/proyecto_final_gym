package com.duoc.proyecto_final;

import com.duoc.proyecto_final.controller.FormularioClienteController;
import com.duoc.proyecto_final.controller.FormularioInscripcionController;
import com.duoc.proyecto_final.dao.ClienteDaoMySql;
import com.duoc.proyecto_final.dao.InscripcionDao;
import com.duoc.proyecto_final.dao.InscripcionDaoMySql;
import com.duoc.proyecto_final.model.Cliente;
import com.duoc.proyecto_final.model.Inscripcion;
import com.duoc.proyecto_final.repository.ClienteRepository;
import com.duoc.proyecto_final.repository.InscripcionRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    private static BorderPane contenedor;
    private static Parent vistaFormularioInscripcion;
    private static FormularioInscripcionController formularioInscripcionController;
    private static InscripcionRepository inscripcionRepository;
    private static ClienteRepository clienteRepository;

    @Override
    public void init() {
        InscripcionDao inscripcionDao = new InscripcionDaoMySql();
        inscripcionRepository = new InscripcionRepository(inscripcionDao);
        clienteRepository = new ClienteRepository(new ClienteDaoMySql(), inscripcionDao);
    }

    @Override
    public void start(Stage ventanaPrincipal) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("principal.fxml"));
        contenedor = loader.load();
        ventanaPrincipal.setTitle("Gimnasio - Clientes e inscripciones");
        ventanaPrincipal.setScene(new Scene(contenedor, 1100, 760));
        mostrarInscripciones();
        ventanaPrincipal.show();
    }

    public static void mostrarInscripciones() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("inscripciones.fxml"));
        contenedor.setCenter(loader.load());
    }

    public static void mostrarFormularioInscripcion() throws IOException {
        cargarFormularioInscripcion();
    }

    public static void mostrarFormularioInscripcion(Inscripcion inscripcion) throws IOException {
        FormularioInscripcionController controller = cargarFormularioInscripcion();
        controller.setInscripcion(inscripcion);
    }

    private static FormularioInscripcionController cargarFormularioInscripcion() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("formulario_inscripcion.fxml"));
        vistaFormularioInscripcion = loader.load();
        formularioInscripcionController = loader.getController();
        contenedor.setCenter(vistaFormularioInscripcion);
        return formularioInscripcionController;
    }

    public static void mostrarNuevoClienteDesdeInscripcion() throws IOException {
        FormularioClienteController controller = cargarFormularioCliente();
        controller.setDesdeInscripcion();
    }

    public static void volverAFormularioInscripcion() {
        contenedor.setCenter(vistaFormularioInscripcion);
    }

    public static void volverAFormularioInscripcion(Cliente cliente) {
        formularioInscripcionController.seleccionarClienteNuevo(cliente);
        contenedor.setCenter(vistaFormularioInscripcion);
    }

    public static void mostrarClientes() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("clientes.fxml"));
        contenedor.setCenter(loader.load());
    }

    public static void mostrarFormularioCliente() throws IOException {
        cargarFormularioCliente();
    }

    public static void mostrarFormularioCliente(Cliente cliente) throws IOException {
        FormularioClienteController controller = cargarFormularioCliente();
        controller.setCliente(cliente);
    }

    private static FormularioClienteController cargarFormularioCliente() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("formulario_cliente.fxml"));
        contenedor.setCenter(loader.load());
        return loader.getController();
    }

    public static InscripcionRepository getInscripcionRepository() {
        return inscripcionRepository;
    }

    public static ClienteRepository getClienteRepository() {
        return clienteRepository;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
