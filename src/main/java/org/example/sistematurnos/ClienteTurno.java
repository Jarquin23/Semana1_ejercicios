package org.example.sistematurnos;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClienteTurno {
    private String nombre;
    private String turno;
    private LocalTime horaAtencion;

    public ClienteTurno(String nombre, String turno) {
        this.nombre = nombre;
        this.turno = turno;
        this.horaAtencion = null;
    }
    public ClienteTurno(String nombre, String turno, LocalTime horaAtencion) {
        this.nombre = nombre;
        this.turno = turno;
        this.horaAtencion = horaAtencion;
    }
    public String getNombre() { return nombre; }
    public String getTurno() { return turno; }
    public LocalTime getHoraAtencion() { return horaAtencion; }

    public void setHoraAtencion(LocalTime horaAtencion) { this.horaAtencion = horaAtencion; }
    public String getHoraFormateada() {
        if (horaAtencion == null) return "Pendiente";
        return horaAtencion.format(DateTimeFormatter.ofPattern("HH:mm"));
    }
    @Override
    public String toString() {
        if (horaAtencion == null) {
            return turno + " - " + nombre;
        }
        return turno + " - " + nombre + " (Atendido: " + getHoraFormateada() + ")";
    }
}
