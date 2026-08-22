package com.example.aplicacionordenamiento;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private TextField tfNumbers;

    @FXML
    private Label lblEstado;

    @FXML
    private Label lblOriginalNum;

    @FXML
    private Label lblOrderedNum;

    @FXML
    protected void ordenarNum() {
        try {
            String texto = tfNumbers.getText();
            if (texto.isEmpty()) {
                lblEstado.setText("Para poder empezar, debes ingresar al menos un número.");
                return;
            }
            String[] partes = texto.split(",");
            int[] numeros = new int[partes.length];

            for (int i = 0; i < partes.length; i++) {
                numeros[i] = Integer.parseInt(partes[i].trim());
            }
            if (numeros.length == 0) {
                lblEstado.setText("Ingresa un número");
                return;
            }
            lblOriginalNum.setText("Números originales: " + arregloToString(numeros));
            int[] numerosOrdenados = burbuja(numeros);
            lblOrderedNum.setText("Números ordenados: " + arregloToString(numerosOrdenados));
            lblEstado.setText("Ordenamiento finalizado");
        }   catch (NumberFormatException e) {
            lblEstado.setText("Debes digitar números válidos");
            lblOriginalNum.setText("Números originales: ");
            lblOrderedNum.setText("Números ordenados: ");
        }   catch (Exception e) {
            lblEstado.setText("Verifica los datos ingresados");
        }
    }
    private int [] burbuja(int[] arreglo) {
        int[] copia = arreglo.clone();
        int n = copia.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (copia[j] > copia[j + 1]) {
                    int temp = copia[j];
                    copia [j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }
        return copia;
    }
    private  String arregloToString(int[] arreglo) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arreglo.length; i++) {
            sb.append(arreglo[i]);
            if (i < arreglo.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
