package com.example.aplicaciondeshacer;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txAction;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblActualAction;
    @FXML
    private Label lblHistory;

    private ArrayList<String> pilaAcciones = new ArrayList<>();


    @FXML
    protected void realizarAccion() {
        try {
            String accion = txAction.getText().trim();
            if (accion.isEmpty()) {
                lblStatus.setText("Ingrese una acción");
                return;
            }
            pilaAcciones.add(accion);
            lblActualAction.setText("Acción actual: " + accion);
            actualizarHistorial();
            txAction.clear();
            txAction.requestFocus();
            lblStatus.setText("La acción '" + accion + "' ha sido realizada correctamente");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void deshacer() {
        try {
            if (pilaAcciones.isEmpty()) {
                lblStatus.setText("No hay acciones para deshacer");
                return;
            }
            String ultimaAccion = pilaAcciones.remove(pilaAcciones.size() - 1);
            if (pilaAcciones.isEmpty()) {
                lblActualAction.setText("Acción actual: (ninguna)");
            } else {
                String nuevaActual = pilaAcciones.get(pilaAcciones.size() - 1);
                lblActualAction.setText("Acción actual: " + nuevaActual);
            }
            actualizarHistorial();
            lblStatus.setText("La acción '" + ultimaAccion + "' ha sido deshecha correctamente.");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void mostrarHistorial() {
        if (pilaAcciones.isEmpty()) {
            lblStatus.setText("El historial está vacío");
            return;
        }
        lblStatus.setText("Mostrando " + pilaAcciones.size() + " acción(es)");
    }
    private void actualizarHistorial() {
        if (pilaAcciones.isEmpty()) {
            lblHistory.setText("(Sin operaciones)");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < pilaAcciones.size(); i++) {
                sb.append((i + 1)).append(") ").append(pilaAcciones.get(i)).append("\n");
            }
            lblHistory.setText(sb.toString());
        }
    }
    @FXML
    private void verificarVacia() {
        if (pilaAcciones.isEmpty()) {
            lblStatus.setText("La pila está vacía");
        } else {
            lblStatus.setText("La pila tiene " + pilaAcciones.size() + " acción(es)");
        }
    }
}
