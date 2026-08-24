package com.example.invertirtexto;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txOriginalText;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblResult;
    @FXML
    private Label lblProcess;

    @FXML
    protected void invertir() {
        try {
            String texto = txOriginalText.getText().trim();
            if (texto.isEmpty()) {
                lblStatus.setText("Ingrese texto para invertir");
                lblResult.setText("Texto original: (vacío)\nTexto invertido: (vacío)");
                lblProcess.setText("(sin proceso)");
                return;
            }
            String invertido = invertirConPila(texto);
            lblResult.setText("Texto original: " + texto + "\nTexto invertido: " + invertido);
            lblStatus.setText("Texto invertido correctamente");
        }   catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
            lblProcess.setText("(sin proceso)");
        }
    }
    private String invertirConPila(String texto) {
        ArrayList<Character> pila = new ArrayList<>();
        StringBuilder proceso = new StringBuilder();
        proceso.append("PUSH (agregar a la pila):\n");
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            pila.add(c);
            proceso.append("   Push: '").append(c).append("' → Pila: ").append(pila).append("\n");
        }
        proceso.append("\nPOP (sacar de la pila para invertir):\n");
        StringBuilder invertido = new StringBuilder();
        while (!pila.isEmpty()) {
            char c = pila.remove(pila.size() - 1);
            invertido.append(c);
            proceso.append("   Pop: '").append(c).append("' → Invertido: ").append(invertido).append("\n");
        }
        lblProcess.setText(proceso.toString());
        return invertido.toString();
    }

    @FXML
    private void limpiar() {
        txOriginalText.clear();
        lblStatus.setText("Estado: esperando texto...");
        lblResult.setText("Texto original: (esperando)\\nTexto invertido: (esperando)");
        lblProcess.setText("(sin proceso)");
        txOriginalText.requestFocus();
    }
}
