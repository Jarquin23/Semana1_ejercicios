package com.example.colabanco;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.LinkedList;
import java.util.Queue;

public class HelloController {
    @FXML
    private Label lblPending;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblLastTurn;
    @FXML
    private Label lblNextTurn;
    @FXML
    private Label lblQueue;

    private Queue<String> colaTurnos = new LinkedList<>();
    private int contadorTurnos = 0;
    private final String PREFIJO = "A";

    @FXML
    protected void generarTurno() {
        try {
            contadorTurnos++;
            String turno = PREFIJO + String.format("%03d", contadorTurnos);
            colaTurnos.offer(turno);
            actualizarVista();
            lblLastTurn.setText("Último turno generado: " + turno);
            lblStatus.setText("El turno " + turno + " ha sido generado correctamente");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void llamarTurno() {
        try {
            if (colaTurnos.isEmpty()) {
                lblStatus.setText("No hay turnos para llamar");
                return;
            }
            String turnoLlamado = colaTurnos.poll();
            actualizarVista();
            lblStatus.setText("Turno " + turnoLlamado + " - ¡Pase a la ventanilla!");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void mostrarSiguiente() {
        try {
            if (colaTurnos.isEmpty()) {
                lblStatus.setText("No hay turnos en la cola");
                lblNextTurn.setText("Próximo turno en cola: (ninguno)");
                return;
            }
            String siguiente = colaTurnos.peek();
            lblNextTurn.setText("Próximo turno en cola: " + siguiente);
            lblStatus.setText("Próximo turno: "+ siguiente);
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void mostrarCola() {
        try {
            if (colaTurnos.isEmpty()) {
                lblStatus.setText("La cola está vacía");
                return;
            }
            lblStatus.setText("Mostrando " + colaTurnos.size() + " turno(s) pendientes");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    private void actualizarVista() {
        lblPending.setText("Turnos pendientes: " + colaTurnos.size());
        if (colaTurnos.isEmpty()) {
            lblQueue.setText("(vacía)");
            lblNextTurn.setText("Próximo turno en cola: (ninguno)");
        } else {
            StringBuilder sb = new StringBuilder();
            int posicion = 1;
            for (String turno : colaTurnos) {
                sb.append(posicion).append(") ").append(turno);
                if (posicion == 1) {
                    sb.append(" ← PRÓXIMO");
                }
                sb.append("\n");
                posicion++;
            }
            lblQueue.setText(sb.toString());
            lblNextTurn.setText("Próximo turno en cola: " + colaTurnos.peek());
        }
    }
}
