package org.example.sistemabiblioteca;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txTitle;
    @FXML
    private TextField txAutor;
    @FXML
    private TextField txYear;
    @FXML
    private TextField txSearch;
    @FXML
    private TextField txBorrow;
    @FXML
    private Label lblAvailable;
    @FXML
    private Label lblStatus;
    @FXML
    private Label lblList;

    private ArrayList<Libro> biblioteca = new ArrayList<>();

    @FXML
    protected void registrarLibro() {
        try {
            String titulo = txTitle.getText().trim();
            String autor = txAutor.getText().trim();
            String anioText = txYear.getText().trim();
            if (titulo.isEmpty() || autor.isEmpty() || anioText.isEmpty()) {
                lblStatus.setText("Complete todos los campos");
                return;
            }
            int anio;
            try {
                anio = Integer.parseInt(anioText);
                if (anio < 0 || anio > 2026) {
                    lblStatus.setText("Año inválido (0-2026)");
                    return;
                }
            }   catch (NumberFormatException e) {
                lblStatus.setText("El año debe ser un úmero entero");
                return;
            }
            for (Libro libro : biblioteca) {
                if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                    lblStatus.setText("El libro '" + titulo + "' ya está registrado");
                    limpiarCamposRegistro();
                    return;
                }
            }
            Libro nuevo = new Libro(titulo, autor, anio);
            biblioteca.add(nuevo);

            actualizarVista();
            lblStatus.setText("✅ Libro '" + titulo + "' registrado correctamente");
            limpiarCamposRegistro();
            txTitle.requestFocus();
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void buscarLibro() {
        try {
            String busqueda = txSearch.getText().trim();
            if (busqueda.isEmpty()) {
                lblStatus.setText("Excribe un título para poder buscar");
                return;
            }
            ArrayList<Libro> resultados = new ArrayList<>();
            for (Libro libro : biblioteca) {
                if (libro.getTitulo().toLowerCase().contains(busqueda.toLowerCase())) {
                    resultados.add(libro);
                }
            }
            if (resultados.isEmpty()) {
                lblStatus.setText("No se encontró '" + busqueda + "'");
            } else if (resultados.size() == 1) {
                Libro libro = resultados.get(0);
                String estado = libro.isDisponible() ? "Disponible" : "Prestado";
                lblStatus.setText("Libro encontrado: " + libro.getTitulo() + " - " + libro.getAutor() + " (" + libro.getAño() + estado);
            } else  {
                StringBuilder sb = new StringBuilder("Se encontraron " + resultados.size() + " libros: ");
                for (int i = 0; i < resultados.size(); i++) {
                    sb.append(resultados.get(i).getTitulo());
                    if (i < resultados.size() - 1) sb.append(", ");
                }
                lblStatus.setText(sb.toString());
            }
            txSearch.clear();
            txSearch.requestFocus();
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void prestarLibro() {
        try {
            String titulo = txTitle.getText().trim();
            if (titulo.isEmpty()) {
                lblStatus.setText("Ingrese el título del libro");
                return;
            }
            Libro encontrado = null;
            for (Libro libro : biblioteca) {
                if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                    encontrado = libro;
                    break;
                }
            }
            if (encontrado == null) {
                lblStatus.setText("No se encontró el libro");
                txBorrow.clear();
                return;
            }
            if (!encontrado.isDisponible()) {
                lblStatus.setText("El libro '" + titulo + "' ya está prestado");
                txBorrow.clear();
                return;
            }
            encontrado.prestar();
            actualizarVista();
            lblStatus.setText("Usted ha prestado el libro '" + titulo + "' ");
            txBorrow.clear();
            txBorrow.requestFocus();
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    @FXML
    private void devolverLibro() {
        try {
            String titulo = txBorrow.getText().trim();
            if (titulo.isEmpty()) {
                lblStatus.setText("Ingrese el título del libro");
                return;
            }
            Libro encontrado = null;
            for (Libro libro : biblioteca) {
                if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                    encontrado = libro;
                    break;
                }
            }
            if (encontrado == null) {
                lblStatus.setText("No se encontró el libro solicitado");
                txBorrow.clear();
                return;
            }
            if (encontrado.isDisponible()) {
                lblStatus.setText("El libro '" + titulo + "' está disponible");
                txBorrow.clear();
                return;
            }
            encontrado.devolver();
            actualizarVista();
            lblStatus.setText("El libro '" + titulo + "' ha sido devuelto correctamente");
            txBorrow.clear();
            txBorrow.requestFocus();
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }
    private void actualizarVista() {
        int total = biblioteca.size();
        int disponibles = 0;
        for (Libro libro : biblioteca) {
            if (libro.isDisponible()) {
                disponibles++;
            }
        }
        lblAvailable.setText("Libros disponibles: " + disponibles + "/" + total);
        if (biblioteca.isEmpty()) {
            lblList.setText("(sin libros)");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < biblioteca.size(); i++) {
                Libro libro = biblioteca.get(i);
                String estado = libro.isDisponible() ? "Sí" : "No";
                sb.append((i + 1)).append(") 📖 ")
                        .append(libro.getTitulo()).append(" - ")
                        .append(libro.getAutor()).append(" (")
                        .append(libro.getAño()).append(") ")
                        .append(estado).append("\n");
            }
            lblList.setText(sb.toString());
        }
    }
    private void limpiarCamposRegistro() {
        txTitle.clear();
        txAutor.clear();
        txYear.clear();
    }
}
