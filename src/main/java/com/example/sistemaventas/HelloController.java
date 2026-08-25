package com.example.sistemaventas;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class HelloController {
    @FXML
    private TextField txProduct;
    @FXML
    private TextField txQuantity;
    @FXML
    private TextField txUnitPrice;
    @FXML
    private Label lblProducts;
    @FXML
    private Label lblSubtotal;
    @FXML
    private Label lblDiscount;
    @FXML
    private Label lblIVA;
    @FXML
    private Label lblTotal;
    @FXML
    private Label lblStatus;

    private ArrayList<String> nombres = new ArrayList<>();
    private ArrayList<Integer> cantidades = new ArrayList<>();
    private ArrayList<Double> precios = new ArrayList<>();
    private final double IVA = 0.13;
    private final double DESCUENTO_MINIMO = 1000.00;
    private final double PORCENTAJE_DESCUENTO = 0.10;

    @FXML
    protected void agregarProducto() {
        try {
            String nombre = txProduct.getText().trim();
            String cantText = txQuantity.getText().trim();
            String precText = txUnitPrice.getText().trim();
            if (nombre.isEmpty() || cantText.isEmpty() || precText.isEmpty()) {
                lblStatus.setText("Complete todos los campos");
                return;
            }
            int cantidad = Integer.parseInt(cantText);
            try {
                if (cantidad <= 0) {
                    lblStatus.setText("La cantidad debe ser mayor a 0");
                    return;
                }
            }   catch (NumberFormatException e) {
                lblStatus.setText("La cantidad debe ser un número entero");
                return;
            }
            double precio;
            try {
                precio = Double.parseDouble(precText);
                if (precio < 0) {
                    lblStatus.setText("El precio no puede ser negativo");
                    return;
                }
            }   catch (NumberFormatException e) {
                lblStatus.setText("El precio debe ser un número válido");
                return;
            }
            nombres.add(nombre);
            cantidades.add(cantidad);
            precios.add(precio);
            actualizarVista();
            lblStatus.setText("Producto '" + nombre + "' agregado correctamente");
            txProduct.clear();
            txQuantity.clear();
            txUnitPrice.clear();
            txProduct.requestFocus();
        } catch (Exception e) {
            lblStatus.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void limpiar() {
        nombres.clear();
        cantidades.clear();
        precios.clear();

        actualizarVista();
        lblStatus.setText("Venta limpiada correctamente");
        txProduct.requestFocus();
    }
    private double calcularSubtotal() {
        double subtotal = 0;
        for (int i = 0; i < precios.size(); i++) {
            subtotal += precios.get(i) * cantidades.get(i);
        }
        return subtotal;
    }
    private double calcularDescuento(double subtotal) {
        if (subtotal >= DESCUENTO_MINIMO) {
            return subtotal * PORCENTAJE_DESCUENTO;
        }
        return 0;
    }
    private double calcularIVA(double subtotal, double descuento) {
        return (subtotal - descuento) * IVA;
    }
    private double calcularTotal(double subtotal, double descuento, double iva) {
        return subtotal - descuento + iva;
    }
    private void actualizarVista() {
        if (nombres.isEmpty()) {
            lblProducts.setText("(sin productos)");
        }   else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < nombres.size(); i++) {
                double totalProduct = precios.get(i) * cantidades.get(i);
                sb.append((i + 1)).append(") ").append(nombres.get(i))
                        .append(" x").append(cantidades.get(i))
                        .append(" = $").append(String.format("%.2f", totalProduct)).append("\n");
            }
            lblProducts.setText(sb.toString());
        }
        double subtotal = calcularSubtotal();
        double descuento = calcularDescuento(subtotal);
        double iva = calcularIVA(subtotal, descuento);
        double total = calcularTotal(subtotal, descuento, iva);
        lblProducts.setText("Subtotal: $" + String.format("%.2f", subtotal));
        if (descuento > 0) {
            lblDiscount.setText("Descuento (" + (int)(PORCENTAJE_DESCUENTO * 100) + "%): $" + String.format("%.2f", descuento));
        } else {
            lblDiscount.setText("Descuento (0%): $0.00");
        }

        lblIVA.setText("IVA (13%): $" + String.format("%.2f", iva));
        lblTotal.setText("TOTAL: $" + String.format("%.2f", total));
    }
}
