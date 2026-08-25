package org.example.sistematurnos;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class HelloController {
    @FXML
    private TextField txClientName;
    @FXML
    private Label lblStadistics;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblPending;
    @FXML
    private Label lblHistory;

    private Queue<ClienteTurno> colaClientes = new LinkedList<>();
    private ArrayList<ClienteTurno> historial = new ArrayList<>();

    private int contadorTurnos = 0;
    private final String PREFIJO = "T";

    @FXML
    protected void registrarCliente() {
        try {
            String nombre = txClientName.getText();
            if (nombre.isEmpty()) {
                lblStatus.setText("El cliente no puede estar vacio.");
                return;
            }
            contadorTurnos++;
            String turno = PREFIJO + String.format("%03d", contadorTurnos);
            ClienteTurno cliente = new ClienteTurno(nombre, turno);
            colaClientes.offer(cliente);
            actualizarVista();
            lblStatus.setText("Cliente '" + nombre + "' registrado con turno " + turno);
            txClientName.clear();
            txClientName.requestFocus();
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void atenderCliente() {
        try {
            if (colaClientes.isEmpty()) {
                lblStatus.setText("No hay clientes para atender");
                return;
            }
            ClienteTurno cliente = colaClientes.poll();
            cliente.setHoraAtencion(LocalTime.now());
            historial.add(cliente);

            actualizarVista();
            lblStatus.setText("Cliente '" + cliente.getNombre() + "' atendido (Turno: " + cliente.getTurno() + ")");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void mostrarPendientes() {
        try {
            if (colaClientes.isEmpty()) {
                lblStatus.setText("No hay clientes pendientes");
                return;
            }
            int cantidad = colaClientes.size();
            lblStatus.setText("Mostrando " + cantidad + " cliente(s) pendiente(s)");

        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    private void actualizarVista() {
        int enCola = colaClientes.size();
        int atendidos = historial.size();
        lblStadistics.setText("Clientes en cola: " + enCola + " | Atendidos: " + atendidos);

        if (colaClientes.isEmpty()) {
            lblPending.setText("(sin clientes)");
        } else {
            StringBuilder sb = new StringBuilder();
            int posicion = 1;
            for (ClienteTurno cliente : colaClientes) {
                sb.append(posicion).append(") ").append(cliente.getTurno())
                        .append(" - ").append(cliente.getNombre());
                if (posicion == 1) {
                    sb.append(" ← PRÓXIMO");
                }
                sb.append("\n");
                posicion++;
            }
            lblPending.setText(sb.toString());
        }
        if (historial.isEmpty()) {
            lblHistory.setText("(sin clientes atendidos)");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < historial.size(); i++) {
                ClienteTurno cliente = historial.get(i);
                sb.append((i + 1)).append(") ").append(cliente.getTurno())
                        .append(" - ").append(cliente.getNombre())
                        .append(" (Atendido: ").append(cliente.getHoraFormateada()).append(")\n");
            }
            lblHistory.setText(sb.toString());
        }
    }
}
