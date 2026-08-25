module org.example.sistematurnos {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.sistematurnos to javafx.fxml;
    exports org.example.sistematurnos;
}