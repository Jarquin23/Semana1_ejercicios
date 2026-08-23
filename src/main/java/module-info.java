module com.example.historialoperaciones {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.historialoperaciones to javafx.fxml;
    exports com.example.historialoperaciones;
}