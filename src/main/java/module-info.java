module com.example.pilanumeros {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.pilanumeros to javafx.fxml;
    exports com.example.pilanumeros;
}