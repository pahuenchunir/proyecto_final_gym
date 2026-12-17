package com.duoc.proyecto_final;

import com.duoc.proyecto_final.controller.FormularioController;
import com.duoc.proyecto_final.dao.InscripcionDao;
import com.duoc.proyecto_final.dao.InscripcionDaoMySql;
import com.duoc.proyecto_final.dao.ClienteDaoMySql;
import com.duoc.proyecto_final.model.Inscripcion;
import com.duoc.proyecto_final.repository.InscripcionRepository;
import com.duoc.proyecto_final.repository.ClienteRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    private static Stage stage;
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
        stage = ventanaPrincipal;
        mostrarPrincipal();
        stage.show();
    }

    public static void mostrarPrincipal() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("principal.fxml"));
        Scene escena = new Scene(loader.load(), 1100, 620);
        stage.setTitle("Gimnasio - Inscripciones");
        stage.setScene(escena);
    }

    public static void mostrarFormulario() throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("formulario.fxml"));
        Scene escena = new Scene(loader.load(), 820, 680);
        stage.setTitle("Gimnasio - Nueva inscripción");
        stage.setScene(escena);
    }

    public static void mostrarFormulario(Inscripcion inscripcion) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("formulario.fxml"));
        Scene escena = new Scene(loader.load(), 820, 680);
        FormularioController controller = loader.getController();
        controller.setInscripcion(inscripcion);
        stage.setTitle("Gimnasio - Editar inscripción " + inscripcion.getCodigo());
        stage.setScene(escena);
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
