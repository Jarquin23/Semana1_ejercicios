module com.example.invertirtexto {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.invertirtexto to javafx.fxml;
    exports com.example.invertirtexto;
}