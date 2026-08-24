package com.example.colaclientes;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.LinkedList;
import java.util.Queue;

public class HelloController {
    @FXML
    private TextField txClient;
    @FXML
    private Label lblQuantity;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblQueue;

    private Queue<String> cola = new LinkedList<>();

    @FXML
    protected void agregarCliente() {
        try {
            String nombre = txClient.getText().trim();
            if (nombre.isEmpty()) {
                lblStatus.setText("Ingresa un nombre para poder iniciar");
                return;
            }
            cola.offer(nombre);
            actualizarVista();
            lblStatus.setText("El cliente '" + nombre + "' ha sido agregado a la cola");
            txClient.clear();
            txClient.requestFocus();
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void atenderCliente() {
        try {
            if (cola.isEmpty()) {
                lblStatus.setText("No hay clientes para atender");
                return;
            }
            String atendido = cola.poll();
            actualizarVista();
            lblStatus.setText("El cliente '" + atendido + "' ha sido atendido");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void mostrarSiguiente() {
        try {
            if (cola.isEmpty()) {
                lblStatus.setText("No hay clientes en la cola");
                return;
            }
            String siguiente = cola.peek();
            lblStatus.setText("El próximo cliente es: " + siguiente);
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void mostrarCola() {
        try {
            if (cola.isEmpty()) {
                lblStatus.setText("La cola está vacía");
                return;
            }
            lblStatus.setText("Mostrando " + cola.size() + " cliente(s)");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    private void actualizarVista() {
        lblQuantity.setText("Clientes en cola: " + cola.size());
        if (cola.isEmpty()) {
            lblQueue.setText("(vacía)");
        } else {
            StringBuilder sb = new StringBuilder();
            int posicion = 1;
            for (String cliente : cola) {
                sb.append(posicion).append(". ").append(cliente);
                if (posicion == 1) {
                    sb.append(" ← PRÓXIMO");
                }
                sb.append("\n");
                posicion++;
            }
            lblQueue.setText(sb.toString());
        }
    }
}
