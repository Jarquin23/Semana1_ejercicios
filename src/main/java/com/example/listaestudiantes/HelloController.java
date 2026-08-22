package com.example.listaestudiantes;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Locale;

public class HelloController {
    @FXML
    private TextField txName;

    @FXML
    private TextField txSearch;

    @FXML
    private TextField txDelete;

    @FXML
    private Label lblQuantity;

    @FXML
    private Label lblState;

    @FXML
    private Label lblList;

    private ArrayList<String> estudiantes = new ArrayList<>();

    @FXML
    protected void agregarEstudiante() {
        String nombre = txName.getText().trim();
        if (nombre.isEmpty()) {
            lblState.setText("Ingrese un nombre válido");
            return;
        }
        if (estudiantes.contains(nombre)) {
            lblState.setText("El estudiante " + nombre + " ya existe");
            txName.clear();
            return;
        }
        estudiantes.add(nombre);
        actualizarVista();
        lblState.setText("El estudiante " + nombre + " ha sido agregado exitosamente");
        txName.clear();
        txName.requestFocus();
    }
    @FXML
    private void buscarEstudiante() {
        String nombre = txSearch.getText().trim();
        if (nombre.isEmpty()) {
            lblState.setText("Ingresa un nombre para poder buscar");
            return;
        }
        ArrayList<String> resultados = new ArrayList<>();
        for (String estudiante : estudiantes) {
            if (estudiante.toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(estudiante);
            }
        }
        if (resultados.isEmpty()) {
            lblState.setText("No se encontraron estudiantes con '" + nombre + "'");
        } else if (resultados.size() == 1) {
            lblState.setText("Se encontró: " + resultados.get(0));
        } else {
            lblState.setText("Se encontraron: " + resultados.size() + " estudiantes "
                    + resultados.toString().replace("[", "").replace("]", ""));
        }
        txSearch.clear();
        txSearch.requestFocus();
    }
    @FXML
    private void eliminarEstudiante() {
        String nombre = txDelete.getText().trim();
        if (nombre.isEmpty()) {
            lblState.setText("Debes ingresar un nombre para poder eliminarlo");
            return;
        }
        if (estudiantes.remove(nombre)) {
            actualizarVista();
            lblState.setText("El estudiante '" + nombre + " ha sido eliminado correctamente");
        }   else {
            ArrayList<String> coincidencias = new ArrayList<>();
            for (String estudiante : estudiantes) {
                if (estudiante.toLowerCase().contains(nombre.toLowerCase())) {
                    coincidencias.add(estudiante);
                }
            }
            if (coincidencias.isEmpty()) {
                lblState.setText("No se encontró al estudiante '" + nombre + "'");
            }
        }
        txDelete.clear();
        txDelete.requestFocus();
    }

    private void actualizarVista() {
        int cantidad = estudiantes.size();
        lblQuantity.setText("Cantidad de estudiantes: " + cantidad);
        if (estudiantes.isEmpty()) {
            lblList.setText("Lista: (vacía)");
        }   else {
            StringBuilder sb = new StringBuilder("Lista:\n");
            for (int i = 0; i < estudiantes.size(); i++) {
                sb.append((i + 1)).append(". ").append(estudiantes.get(i)).append("\n");
            }
            lblList.setText(sb.toString());
        }
    }
}
