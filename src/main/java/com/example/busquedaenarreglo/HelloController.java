package com.example.busquedaenarreglo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField tfNumber;

    @FXML
    private Label lblEstado;

    @FXML
    private Label lblResult;

    @FXML
    private Label lblPosition;

    @FXML
    private Label lblQuantity;

    private int[] arreglo = {10, 25, 30, 11, 7, 40, 85, 15, 50, 95};

    @FXML
    protected void buscarNumero() {
        try {
            if (tfNumber.getText().isEmpty()) {
                lblEstado.setText("Mae, debes escribir un número para poder buscarlo.");
                return;
            }
            int numeroBuscado = Integer.parseInt(tfNumber.getText());
            ArrayList<Integer> posiciones = new ArrayList<>();
            for (int i = 0; i < arreglo.length; i++) {
                if (arreglo[i] == numeroBuscado) {
                    posiciones.add(i);
                }
            }
            if (posiciones.isEmpty()) {
                lblResult.setText("El número " + numeroBuscado + " no existe");
                lblPosition.setText("Posición: -");
                lblQuantity.setText("Cantidad: 0");
                lblEstado.setText("Búsqueda finalizada.");
                lblResult.setStyle("-fx-text-fill: red; -fx-font-size: 14px; -fx-font-weight: bold;");
            }   else {
                lblResult.setText("El número " + numeroBuscado + " existe");
                String textoPosicion = posiciones.toString()
                        .replace("[", "").replace("]", "");
                lblPosition.setText("Posiciones: " + textoPosicion);
                lblQuantity.setText("Cantidad: " + posiciones.size() + "vez / veces");
                lblEstado.setText("Búsqueda finalizada. Se encontró " + posiciones.size() + " coincidencia(s)");
                lblResult.setStyle("-fx-text-fill: green; -fx-font-size: 14px; -fx-font-weight: bold;");
            }
        }   catch (NumberFormatException e) {
            lblEstado.setText("Ingrese un número válido");
            lblResult.setText("Resultado: ");
            lblPosition.setText("Posiciones: ");
            lblQuantity.setText("Cantidad: ");
        }
    }
}
