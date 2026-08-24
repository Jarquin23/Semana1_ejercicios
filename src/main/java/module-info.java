module com.example.colaimpresion {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.colaimpresion to javafx.fxml;
    exports com.example.colaimpresion;
}