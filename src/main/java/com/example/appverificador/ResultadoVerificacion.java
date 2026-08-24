package com.example.appverificador;

public class ResultadoVerificacion {
    boolean esCorrecto;
    int totalParentesis;
    int maxAnidamiento;
    String mensaje;

    ResultadoVerificacion(boolean esCorrecto, int totalParentesis, int maxAnidamiento, String mensaje) {
        this.esCorrecto = esCorrecto;
        this.totalParentesis = totalParentesis;
        this.maxAnidamiento = maxAnidamiento;
        this.mensaje = mensaje;
    }
}
