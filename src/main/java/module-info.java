module com.duoc.proyecto_final {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.duoc.proyecto_final to javafx.fxml;
    opens com.duoc.proyecto_final.controller to javafx.fxml;
    opens com.duoc.proyecto_final.model to javafx.base;

    exports com.duoc.proyecto_final;
}
