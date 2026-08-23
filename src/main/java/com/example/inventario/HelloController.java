package com.example.inventario;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txAddName;
    @FXML
    private TextField txAddQuantity;
    @FXML
    private TextField txAddPrice;
    @FXML
    private TextField txSearch;
    @FXML
    private TextField txModifyName;
    @FXML
    private TextField txModifyQuantity;
    @FXML
    private TextField txDelete;
    @FXML
    private Label lblResumen;
    @FXML
    private Label lblState;
    @FXML
    private Label lblList;

    private ArrayList<Producto> inventario = new ArrayList<>();

    @FXML
    protected void agregarProducto() {
        try {
            String nombre = txAddName.getText().trim();
            String cantidadText = txAddQuantity.getText().trim();
            String precioText = txAddPrice.getText().trim();

            if (nombre.isEmpty() || cantidadText.isEmpty() || precioText.isEmpty()) {
                lblState.setText("Complete todos los campos");
                return;
            }
            int cantidad;
            try {
                cantidad = Integer.parseInt(cantidadText);
                if (cantidad <= 0) {
                    lblState.setText("La cantidad debe ser mayor a 0");
                    return;
                }
            }   catch (NumberFormatException e) {
                lblState.setText("La cantidad debe ser un número entero");
                return;
            }
            double precio;
            try {
                precio = Double.parseDouble(precioText);
                if (precio < 0) {
                    lblState.setText("El precio no puede ser negativo");
                    return;
                }
            }   catch (NumberFormatException  e) {
                lblState.setText("El precio debe ser un número válido");
                return;
            }

            for (Producto p : inventario) {
                if (p.getNombre().equalsIgnoreCase(nombre)) {
                    lblState.setText("El producto '" + "' ya existe");
                    limpiarCamposAgregar();
                    return;
                }
            }
            Producto nuevo = new Producto(nombre, cantidad, precio);
            inventario.add(nuevo);

            actualizarVista();
            lblState.setText("El producto '" + nombre + "' ha sido agregado correctamente");
            limpiarCamposAgregar();
            txAddName.requestFocus();
        } catch (Exception e) {
            lblState.setText("Ocurrió un inconveniente al agregar el producto");
        }
    }
    @FXML
    private void buscarProducto() {
        try {
            String nombre = txSearch.getText().trim();
            if (nombre.isEmpty()) {
                lblState.setText("Debes escribir un nombre para poder buscar");
                return;
            }
            ArrayList<Producto> resultados = new ArrayList<>();
            for (Producto p : inventario) {
                if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())){
                    resultados.add(p);
                }
            }
            if (resultados.isEmpty()) {
                lblState.setText("No se encontró '" + nombre + "'");
            } else {
                StringBuilder sb = new StringBuilder("Se encontraron " + resultados.size() + " producto(s): ");
                for (Producto p : resultados) {
                    sb.append(p.getNombre()).append(" (Cant: ").append(p.getCantidad())
                            .append(", $").append(String.format("%.2f", p.getPrecio())).append("), ");
                }
                lblState.setText(sb.substring(0, sb.length() - 2));
            }
            txSearch.clear();
            txSearch.requestFocus();
        } catch (Exception e) {
            lblState.setText("Ocurrió un inconveniente al buscar");
        }
    }
    @FXML
    private void modificarCantidad() {
        try {
            String nombre = txModifyName.getText().trim();
            String nuevaCantidadText = txModifyQuantity.getText().trim();

            if (nombre.isEmpty() || nuevaCantidadText.isEmpty()) {
                lblState.setText("Complete todos los campos");
                return;
            }
            int nuevaCantidad;
            try {
                nuevaCantidad = Integer.parseInt(nuevaCantidadText);
                if (nuevaCantidad < 0) {
                    lblState.setText("La cantidad no puede ser negativa");
                    return;
                }
            } catch (NumberFormatException e) {
                lblState.setText("La cantidad debe ser un número entero");
                return;
            }
            Producto encontrado = null;
            for (Producto p : inventario) {
                if (p.getNombre().equalsIgnoreCase(nombre)) {
                    encontrado = p;
                    break;
                }
            }
            if (encontrado == null) {
                ArrayList<String> sugerencias = new ArrayList<>();
                for (Producto p : inventario) {
                    if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                        sugerencias.add(p.getNombre());
                    }
                }
                if (sugerencias.isEmpty()) {
                    lblState.setText("No se encontró el producto");
                } else {
                    lblState.setText("No se encontró '" + nombre + "'. ¿Quisiste decir: "
                            + String.join(", ", sugerencias) + "?");
                }
                return;
            }
        } catch (Exception e) {
            lblState.setText("Ocurrió un problems al modificar");
        }
    }
    @FXML
    private void eliminarProducto() {
        try {
            String nombre = txDelete.getText().trim();

            if (nombre.isEmpty()) {
                lblState.setText("Ingrese un nombre para eliminar");
                return;
            }
            Producto eliminado = null;
            for (Producto p : inventario) {
                if (p.getNombre().equalsIgnoreCase(nombre)) {
                    eliminado = p;
                    break;
                }
            }
            if (eliminado != null) {
                inventario.remove(eliminado);
                actualizarVista();
                lblState.setText("🗑️ Producto '" + nombre + "' eliminado correctamente");
            } else {
                // Sugerencias
                ArrayList<String> sugerencias = new ArrayList<>();
                for (Producto p : inventario) {
                    if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                        sugerencias.add(p.getNombre());
                    }
                }
                if (sugerencias.isEmpty()) {
                    lblState.setText("No se encontró el producto");
                } else {
                    lblState.setText("No se encontró '" + nombre + "'. ¿Quisiste decir: "
                            + String.join(", ", sugerencias) + "?");
                }
            }
            txDelete.clear();
            txDelete.requestFocus();
        } catch (Exception e) {
            lblState.setText("Ocurrió un problema al querer eliminar el producto");
        }
    }
    private void actualizarVista() {
        int totalProductos = inventario.size();
        double valorTotal = calcularValorTotal();

        lblResumen.setText(String.format("Productos: %d | Valor total: $%.2f", totalProductos, valorTotal));
        if (inventario.isEmpty()) {
            lblList.setText("📋 Lista de productos:\n(vacía)");
        } else {
            StringBuilder sb = new StringBuilder("Lista de productos:\n");
            for (int i = 0; i < inventario.size(); i++) {
                Producto p = inventario.get(i);
                sb.append((i + 1)).append(". ").append(p.toString()).append("\n");
            }
            lblList.setText(sb.toString());
        }
    }
    private double calcularValorTotal() {
        double total = 0;
        for (Producto p : inventario) {
            total += p.getValorTotal();
        }
        return total;
    }
    private void limpiarCamposAgregar() {
        txAddName.clear();
        txAddQuantity.clear();
        txAddPrice.clear();
    }
}
