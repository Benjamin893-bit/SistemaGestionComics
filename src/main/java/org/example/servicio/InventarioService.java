package org.example.servicio;

import org.example.dao.EditorialDAO;
import org.example.dao.PublicacionDAO;
import org.example.modelo.ComicGrapa;
import org.example.modelo.Editorial;
import org.example.modelo.NovelaGrafica;
import org.example.modelo.Publicacion;

import java.sql.SQLException;
import java.util.List;

public class InventarioService {
    private final PublicacionDAO publicacionDAO;
    private final EditorialDAO editorialDAO;

    public InventarioService() {
        this.publicacionDAO = new PublicacionDAO();
        this.editorialDAO = new EditorialDAO();
    }

    public List<Editorial> obtenerEditoriales() throws SQLException {
        return editorialDAO.listarTodas();
    }

    public List<Publicacion> obtenerPublicaciones() throws SQLException {
        return publicacionDAO.listarTodas();
    }

    public void guardarPublicacion(Publicacion pub) throws Exception {
        validarPublicacion(pub);
        if (!publicacionDAO.insertar(pub)) {
            throw new Exception("No se pudo guardar la publicación en la base de datos.");
        }
    }

    public void actualizarPublicacion(Publicacion pub) throws Exception {
        if (pub.getIdPublicacion() <= 0) {
            throw new IllegalArgumentException("Selecciona una publicación válida para actualizar.");
        }
        validarPublicacion(pub);
        if (!publicacionDAO.actualizar(pub)) {
            throw new Exception("No se pudo actualizar la publicación.");
        }
    }

    public void eliminarPublicacion(int idPublicacion) throws Exception {
        if (idPublicacion <= 0) {
            throw new IllegalArgumentException("Selecciona una publicación válida para eliminar.");
        }
        if (!publicacionDAO.eliminar(idPublicacion)) {
            throw new Exception("No se pudo eliminar la publicación.");
        }
    }

    private void validarPublicacion(Publicacion pub) {
        if (pub.getTitulo() == null || pub.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (pub.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        if (pub.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        if (pub.getEditorial() == null) {
            throw new IllegalArgumentException("Debes seleccionar una editorial.");
        }

        if (pub instanceof ComicGrapa grapa) {
            if (grapa.getNumeroEdicion() <= 0) {
                throw new IllegalArgumentException("El número de edición debe ser mayor a 0.");
            }
        } else if (pub instanceof NovelaGrafica novela) {
            if (novela.getTipoTapa() == null || novela.getTipoTapa().trim().isEmpty()) {
                throw new IllegalArgumentException("Debes indicar el tipo de tapa.");
            }
        }
    }
}
