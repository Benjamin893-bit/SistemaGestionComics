package org.example.modelo;

public class ComicGrapa extends Publicacion {
    private int numeroEdicion;

    public ComicGrapa() {}

    public ComicGrapa(int idPublicacion, String titulo, double precio, int stock, Editorial editorial, int numeroEdicion) {
        super(idPublicacion, titulo, precio, stock, editorial);
        this.numeroEdicion = numeroEdicion;
    }

    public int getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(int numeroEdicion) { this.numeroEdicion = numeroEdicion; }

    @Override
    public String getTipoPublicacion() {
        return "GRAPA";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Edición #" + numeroEdicion;
    }
}
