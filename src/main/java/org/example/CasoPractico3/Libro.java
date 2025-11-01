package org.example.CasoPractico3;

public class Libro {
    private String titulo;
    private String autor;
    private int pagina;
    private int precio;

    public Libro(String titulo, String autor, int pagina, int precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.pagina = pagina;
        this.precio = precio;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPagina() {
        return pagina;
    }

    public int getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", páginas='" + pagina + '\'' +
                ", precio=" + precio +
                '}';
    }
}
