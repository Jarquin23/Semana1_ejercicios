module com.example.colabanco {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.colabanco to javafx.fxml;
    exports com.example.colabanco;
}