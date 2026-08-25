module org.example.sistemabiblioteca {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.sistemabiblioteca to javafx.fxml;
    exports org.example.sistemabiblioteca;
}