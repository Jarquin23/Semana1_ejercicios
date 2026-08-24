module com.example.appverificador {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.appverificador to javafx.fxml;
    exports com.example.appverificador;
}