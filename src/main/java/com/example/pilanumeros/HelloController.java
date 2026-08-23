package com.example.pilanumeros;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txNumber;
    @FXML
    private Label lblInfo;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblPila;

    private ArrayList<Integer> pila = new ArrayList<>();

    @FXML
    protected void push() {
        try {
            String texto = txNumber.getText().trim();
            if (texto.isEmpty()) {
                lblStatus.setText("Ingresa un número");
                return;
            }
            int numero = Integer.parseInt(texto);
            pila.add(numero);
            actualizarVista();
            lblStatus.setText("Número " + numero + " agregado a la pila (Push)");
            txNumber.clear();
            txNumber.requestFocus();
        }   catch (NumberFormatException e) {
            lblStatus.setText("Ingresa un número válido");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void pop() {
        try {
            if (pila.isEmpty()) {
                lblStatus.setText("La pila está vacía (Pop)");
                return;
            }
            int eliminado = pila.remove(pila.size());
            actualizarVista();
            lblStatus.setText("Número " + eliminado + " ha sido eliminado de la pila(Pop)");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void peek() {
        try {
            if (pila.isEmpty()) {
                lblStatus.setText("La pila está vacía (Peek)");
                return;
            }
            int tope = pila.get(pila.size() - 1);
            lblStatus.setText("Tope de la pila: " + tope);
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void mostrarPila() {
        try {
            if (pila.isEmpty()) {
                lblStatus.setText("La pila está vacía");
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Pila (Tamaño: ").append(pila.size()).append("):\n");
            for (int i = pila.size() - 1; i >= 0; i--) {
                sb.append("  ").append(pila.get(i));
                if (i == pila.size() - 1) {
                    sb.append(" ← Tope");
                }
                sb.append("\n");
            }
            lblPila.setText(sb.toString());
            lblStatus.setText("Mostrando pila completa");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    private void actualizarVista() {
        int tamaño = pila.size();
        boolean vacia = pila.isEmpty();
        String estadoVacia = vacia ? "Sí" : "No";
        lblInfo.setText("Tamaño: " + tamaño + " | ¿Vacía? " + estadoVacia);
        if (vacia) {
            lblPila.setText("(vacía)");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = pila.size() - 1; i >= 0; i--) {
                sb.append("[").append(pila.get(i)).append("]");
                if (i == pila.size() - 1) {
                    sb.append(" ← Tope");
                }
                sb.append("\n");
            }
            lblPila.setText(sb.toString());
        }
    }
}
