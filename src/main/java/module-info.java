module com.example.listaestudiantes {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.listaestudiantes to javafx.fxml;
    exports com.example.listaestudiantes;
}