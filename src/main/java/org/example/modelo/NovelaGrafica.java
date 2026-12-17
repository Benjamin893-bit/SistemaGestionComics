package org.example.modelo;

public class NovelaGrafica extends Publicacion {
    private String tipoTapa;

    public NovelaGrafica() {}

    public NovelaGrafica(int idPublicacion, String titulo, double precio, int stock, Editorial editorial, String tipoTapa) {
        super(idPublicacion, titulo, precio, stock, editorial);
        this.tipoTapa = tipoTapa;
    }

    public String getTipoTapa() { return tipoTapa; }
    public void setTipoTapa(String tipoTapa) { this.tipoTapa = tipoTapa; }

    @Override
    public String getTipoPublicacion() {
        return "NOVELA_GRAFICA";
    }

    @Override
    public String getDetalleEspecifico() {
        return "Formato: " + tipoTapa;
    }
}
