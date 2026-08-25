module com.example.sistemaventas {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistemaventas to javafx.fxml;
    exports com.example.sistemaventas;
}