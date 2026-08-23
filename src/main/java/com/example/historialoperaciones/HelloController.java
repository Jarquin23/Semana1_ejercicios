package com.example.historialoperaciones;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txNum1;
    @FXML
    private TextField txNum2;
    @FXML
    private Label lblResult;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblHistory;

    private ArrayList<String> historial = new ArrayList<>();

    @FXML
    protected void sumar() {
        try {
            double num1 = obtenerNumero1();
            double num2 = obtenerNumero2();
            double resultado = num1 + num2;
            mostrarResultado(resultado);

            String operacion = num1 + " + " + num2 + " + " + formatear(resultado);
            agregarAlHistorial(operacion);
            lblStatus.setText("Suma realizada correctamente");
        }   catch (NumberFormatException e) {
            lblStatus.setText("Ingresa números válildos");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void restar() {
        try {
            double num1 = obtenerNumero1();
            double num2 = obtenerNumero2();
            double resultado = num1 - num2;
            mostrarResultado(resultado);

            String operacion = num1 + " - " + num2 + " = " + formatear(resultado);
            agregarAlHistorial(operacion);
            lblStatus.setText("Resta realizada correctamente");
        }   catch (NumberFormatException e) {
            lblStatus.setText("Ingresa números válidos");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void multiplicar() {
        try {
            double num1 = obtenerNumero1();
            double num2 = obtenerNumero2();
            double resultado = num1 * num2;
            mostrarResultado(resultado);
            String operacion = num1 + " * " + num2 + " = " + formatear(resultado);
            agregarAlHistorial(operacion);

            lblStatus.setText("Multiplicación realizada correctamente");
        }   catch (NumberFormatException e) {
            lblStatus.setText("Ingresa números válidos");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void dividir() {
        try {
            double num1 = obtenerNumero1();
            double num2 = obtenerNumero2();
            if (num2 == 0) {
                lblStatus.setText("No se puede hacer una división entre 0");
                return;
            }
            double resultado = num1 / num2;
            mostrarResultado(resultado);
            String operacion = num1 + " / " + num2 + " = " + formatear(resultado);
            agregarAlHistorial(operacion);

            lblStatus.setText("División realizada correctamente");
        }   catch (NumberFormatException e) {
            lblStatus.setText("Ingrese números válidos");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    private double obtenerNumero1() throws NumberFormatException {
        String texto = txNum1.getText().trim();
        if (texto.isEmpty()) {
            throw new NumberFormatException("Número 1 vacío");
        }
        return Double.parseDouble(texto);
    }

    private double obtenerNumero2() throws NumberFormatException {
        String texto = txNum2.getText().trim();
        if (texto.isEmpty()) {
            throw new NumberFormatException("Número 2 vacío");
        }
        return Double.parseDouble(texto);
    }

    private void mostrarResultado(double resultado) {
        lblResult.setText(formatear(resultado));
    }

    private String formatear(double numero) {
        return String.format("%2f", numero);
    }

    private void agregarAlHistorial(String operacion) {
        historial.add(operacion);
        actualizarHistorial();
    }

    private void actualizarHistorial() {
        if (historial.isEmpty()) {
            lblHistory.setText("(Sin operaciones)");
        }   else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < historial.size(); i++) {
                sb.append((i + 1)).append(") ").append(historial.get(i)).append("\n");
            }
            lblHistory.setText(sb.toString());
        }
    }

    @FXML
    private void mostrarHistorial() {
        if (historial.isEmpty()) {
            lblStatus.setText("El historial est[a vacío");
        }   else {
            lblStatus.setText("Mostrando " + historial.size() + " operaciones");
        }
    }

    @FXML
    private void limpiar() {
        txNum1.clear();
        txNum2.clear();
        lblResult.setText("0.00");
        lblStatus.setText("Campos limpiados");
        txNum1.requestFocus();
    }
}
