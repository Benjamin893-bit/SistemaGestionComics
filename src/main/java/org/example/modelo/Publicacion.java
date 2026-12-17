package org.example.modelo;

public abstract class Publicacion {
    private int idPublicacion;
    private String titulo;
    private double precio;
    private int stock;
    private Editorial editorial; // Relación con objeto Editorial

    public Publicacion() {}

    public Publicacion(int idPublicacion, String titulo, double precio, int stock, Editorial editorial) {
        this.idPublicacion = idPublicacion;
        this.titulo = titulo;
        this.precio = precio;
        this.stock = stock;
        this.editorial = editorial;
    }

    // Metodos abstractos que cada clase hija usara a su propia manera
    public abstract String getTipoPublicacion();
    public abstract String getDetalleEspecifico();

    public int getIdPublicacion() { return idPublicacion; }
    public void setIdPublicacion(int idPublicacion) { this.idPublicacion = idPublicacion; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public Editorial getEditorial() { return editorial; }
    public void setEditorial(Editorial editorial) { this.editorial = editorial; }
}
