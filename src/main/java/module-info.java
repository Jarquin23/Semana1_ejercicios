module com.example.busquedaenarreglo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.busquedaenarreglo to javafx.fxml;
    exports com.example.busquedaenarreglo;
}