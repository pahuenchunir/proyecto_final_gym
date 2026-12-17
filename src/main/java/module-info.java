module com.duoc.proyecto_final {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.duoc.proyecto_final to javafx.fxml;
    exports com.duoc.proyecto_final;
}