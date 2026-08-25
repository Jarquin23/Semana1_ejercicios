package org.example.editor;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextArea taText;
    @FXML
    private Label lblEstados;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblHistory;
    @FXML
    private Label lblStack;

    private ArrayList<String> pilaDeshacer = new ArrayList<>();  // Estados guardados
    private ArrayList<String> pilaRehacer = new ArrayList<>();

    @FXML
    protected void guardarCambio() {
        try {
            String textoActual = taText.getText();

            // Verificar si el texto cambió realmente
            if (!pilaDeshacer.isEmpty() && pilaDeshacer.get(pilaDeshacer.size() - 1).equals(textoActual)) {
                lblStatus.setText("El texto no ha cambiado, no se guardó nada");
                return;
            }
            pilaDeshacer.add(textoActual);
            pilaRehacer.clear();
            actualizarVista();
            lblStatus.setText("Cambio guardado: '" + textoActual + "'");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void deshacer() {
        try {
            if (pilaDeshacer.size() <= 1) {
                lblStatus.setText("No hay cambios para deshacer");
                return;
            }
            String estadoActual = pilaDeshacer.remove(pilaDeshacer.size() - 1);
            pilaRehacer.add(estadoActual);
            String estadoAnterior = pilaDeshacer.get(pilaDeshacer.size() - 1);
            taText.setText(estadoAnterior);

            actualizarVista();
            lblStatus.setText("↩️ Deshacer: '" + estadoAnterior + "'");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void rehacer() {
        try {
            if (pilaRehacer.isEmpty()) {
                lblStatus.setText("No hay cambios para rehacer");
                return;
            }
            String estadoRehacer = pilaRehacer.remove(pilaRehacer.size() - 1);
            pilaDeshacer.add(estadoRehacer);
            taText.setText(estadoRehacer);
            actualizarVista();
            lblStatus.setText("↪️ Rehacer: '" + estadoRehacer + "'");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void limpiar() {
        try {
            taText.clear();
            pilaDeshacer.clear();
            pilaRehacer.clear();
            pilaDeshacer.add("");
            actualizarVista();
            lblStatus.setText("Editor limpiado correctamente");

        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    private void actualizarVista() {
        int totalEstados = pilaDeshacer.size();
        lblEstados.setText("Estados guardados: " + totalEstados);
        lblStack.setText("Deshacer: " + pilaDeshacer.size() + " estados | Rehacer: " + pilaRehacer.size() + " estados");
        actualizarHistorial();
        if (!pilaDeshacer.isEmpty()) {
        }
    }
    private void actualizarHistorial() {
        if (pilaDeshacer.isEmpty()) {
            lblHistory.setText("(sin historial)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < pilaDeshacer.size(); i++) {
            String estado = pilaDeshacer.get(i);
            String mostrar = estado.isEmpty() ? "\"\"" : "\"" + estado + "\"";
            sb.append((i + 1)).append(") ").append(mostrar);
            if (i == pilaDeshacer.size() - 1) {
                sb.append(" ← ACTUAL");
            }
            sb.append("\n");
        }
        if (!pilaRehacer.isEmpty()) {
            sb.append("\n--- Estados en rehacer ---\n");
            for (int i = 0; i < pilaRehacer.size(); i++) {
                String estado = pilaRehacer.get(i);
                String mostrar = estado.isEmpty() ? "\"\"" : "\"" + estado + "\"";
                sb.append("  ").append(mostrar);
                if (i == pilaRehacer.size() - 1) {
                    sb.append(" ← PRÓXIMO A REHACER");
                }
                sb.append("\n");
            }
        }
        lblHistory.setText(sb.toString());
    }
}
