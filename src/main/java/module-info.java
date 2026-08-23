module com.example.aplicaciondeshacer {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.aplicaciondeshacer to javafx.fxml;
    exports com.example.aplicaciondeshacer;
}