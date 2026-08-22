module com.example.aplicacionordenamiento {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.aplicacionordenamiento to javafx.fxml;
    exports com.example.aplicacionordenamiento;
}