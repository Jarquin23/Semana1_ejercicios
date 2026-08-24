module com.example.colaclientes {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.colaclientes to javafx.fxml;
    exports com.example.colaclientes;
}