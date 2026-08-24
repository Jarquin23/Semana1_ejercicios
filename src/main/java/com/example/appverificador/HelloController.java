package com.example.appverificador;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txExpression;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblResult;
    @FXML
    private Label lblDetails;

    @FXML
    protected void verificar() {
        try {
            String expresion = txExpression.getText();
            if (expresion.isEmpty()) {
                lblStatus.setText("Ingrese una expresión");
                lblResult.setText("(expresión vacía)");
                lblDetails.setText("(sin detalles)");
                return;
            }
            ResultadoVerificacion resultado = verificarBalance(expresion);
            mostrarResultado(resultado);
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
            lblResult.setText("Ocurrió un error en la verificación");
            lblDetails.setText("(sin detalles)");
        }
    }
    private ResultadoVerificacion verificarBalance(String expresion) {
        ArrayList<Character> pila = new ArrayList<>();
        int totalParentesis = 0;
        int maxAnidamiento = 0;
        int anidamientoActual = 0;
        String errores = "";
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(') {
                pila.add(c);
                totalParentesis++;
                anidamientoActual++;
                if (anidamientoActual > maxAnidamiento) {
                    maxAnidamiento = anidamientoActual;
                }
            } else if (c == ')') {
                if (pila.isEmpty()) {
                    errores = "Paréntesis de cierra sin apertura en posición " + i;
                    return new ResultadoVerificacion(false, totalParentesis, maxAnidamiento, errores);
                }
                pila.remove(pila.size() - 1);
                totalParentesis++;
                anidamientoActual--;
            }
        }
        if (!pila.isEmpty()) {
            errores = "Faltan " + pila.size() + " paréntesis de cierre";
            return new ResultadoVerificacion(false, totalParentesis, maxAnidamiento, errores);
        }
        return new ResultadoVerificacion(true, totalParentesis, maxAnidamiento, errores);
    }
    private void mostrarResultado(ResultadoVerificacion resultado) {
        if (resultado.esCorrecto) {
            lblResult.setText("Expresión correcta");
            lblStatus.setText("Los paréntesis están balanceados correctamente");
            String detalle = "• Paréntesis totales: " + resultado.totalParentesis + "\n" +
                    "• Nivel máximo de anidamiento: " + resultado.maxAnidamiento + "\n" +
                    "• Estado: " + resultado.mensaje;
            lblDetails.setText(detalle);
        }   else {
            lblResult.setText("Expresión incorrecta");
            lblStatus.setText("Error: " + resultado.mensaje);
            String detalle = "• Paréntesis totales: " + resultado.totalParentesis + "\n" +
                    "• Nivel máximo de anidamiento: " + resultado.maxAnidamiento + "\n" +
                    "• Error: " + resultado.mensaje;
            lblDetails.setText(detalle);
        }
    }
    @FXML
    private void limpiar() {
        txExpression.clear();
        lblStatus.setText("Estado: esperando expresión...");
        lblResult.setText("(esperando verificación)");
        lblDetails.setText("(sin detalles)");
        txExpression.requestFocus();
    }
}
