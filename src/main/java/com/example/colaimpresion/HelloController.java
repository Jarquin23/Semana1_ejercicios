package com.example.colaimpresion;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.LinkedList;
import java.util.Queue;

public class HelloController {
    @FXML
    private TextField txDocument;
    @FXML
    private Label lblPendingDocs;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblQueue;

    private Queue<String> colaDocumentos = new LinkedList<>();

    @FXML
    protected void agregarDocumento() {
        try {
            String documento = txDocument.getText().trim();

            if (documento.isEmpty()) {
                lblStatus.setText("Ingrese un nombre de documento");
                return;
            }
            colaDocumentos.offer(documento);
            actualizarVista();
            lblStatus.setText("El documento '" + documento + "' ha sido agregado a la cola");
            txDocument.clear();
            txDocument.requestFocus();
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void imprimirDocumento() {
        try {
            if (colaDocumentos.isEmpty()) {
                lblStatus.setText("No hay documentos para imprimir");
                return;
            }
            String documento = colaDocumentos.poll();
            actualizarVista();
            lblStatus.setText("Documento '" + documento + "' impreso correctamente");
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
            return;
        }
    }

    @FXML
    private void mostrarSiguiente() {
        try {
            if (colaDocumentos.isEmpty()) {
                lblStatus.setText("No hay documentos en la cola");
                return;
            }
            String siguiente = colaDocumentos.peek();
            lblStatus.setText("El siguiente documento es: " + siguiente);
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void mostrarCola() {
        try {
            if (colaDocumentos.isEmpty()) {
                lblStatus.setText("La cola de impresión está vacía");
                return;
            }

            lblStatus.setText("Mostrando " + colaDocumentos.size() + " documento(s)");

        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    private void actualizarVista() {
        lblPendingDocs.setText("Documentos pendientes: " + colaDocumentos.size());
        if (colaDocumentos.isEmpty()) {
            lblQueue.setText("(vacía)");
        } else {
            StringBuilder sb = new StringBuilder();
            int posicion = 1;
            for (String doc : colaDocumentos) {
                sb.append(posicion).append(") ").append(doc);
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
