package org.example.sistemabiblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private int año;
    private boolean disponible;

    public Libro(String titulo, String autor, int año) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
        this.disponible =true;
    }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAño() { return año; }
    public boolean isDisponible() { return disponible; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setAño(int año) { this.año = año; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public void prestar(){ this.disponible = false; }
    public void devolver(){ this.disponible = true; }

    @Override
    public String toString(){
        String estado = disponible?"Si":"No";
        return titulo + " - " + autor + " (" + año + ") " + estado;
    }
}
