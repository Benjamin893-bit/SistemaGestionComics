package org.example.dao;

import org.example.config.ConexionDB;
import org.example.modelo.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PublicacionDAO {

    // CREATE
    public boolean insertar(Publicacion pub) throws SQLException {
        String sql = "INSERT INTO publicacion (titulo, precio, stock, tipo_publicacion, numero_edicion, tipo_tapa, id_editorial) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pub.getTitulo());
            ps.setDouble(2, pub.getPrecio());
            ps.setInt(3, pub.getStock());
            ps.setString(4, pub.getTipoPublicacion());

            if (pub instanceof ComicGrapa) {
                ps.setInt(5, ((ComicGrapa) pub).getNumeroEdicion());
                ps.setNull(6, Types.VARCHAR);
            } else if (pub instanceof NovelaGrafica) {
                ps.setNull(5, Types.INTEGER);
                ps.setString(6, ((NovelaGrafica) pub).getTipoTapa());
            }

            ps.setInt(7, pub.getEditorial().getIdEditorial());
            return ps.executeUpdate() > 0;
        }
    }

    // READ (Con INNER JOIN para traer los datos completos de la Editorial)
    public List<Publicacion> listarTodas() throws SQLException {
        List<Publicacion> lista = new ArrayList<>();
        String sql = "SELECT p.id_publicacion, p.titulo, p.precio, p.stock, p.tipo_publicacion, " +
                "p.numero_edicion, p.tipo_tapa, e.id_editorial, e.nombre AS nombre_editorial, e.pais " +
                "FROM publicacion p " +
                "INNER JOIN editorial e ON p.id_editorial = e.id_editorial " +
                "ORDER BY p.id_publicacion DESC";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Editorial editorial = new Editorial(
                        rs.getInt("id_editorial"),
                        rs.getString("nombre_editorial"),
                        rs.getString("pais")
                );

                String tipo = rs.getString("tipo_publicacion");
                Publicacion pub;

                if ("GRAPA".equalsIgnoreCase(tipo)) {
                    pub = new ComicGrapa(
                            rs.getInt("id_publicacion"),
                            rs.getString("titulo"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            editorial,
                            rs.getInt("numero_edicion")
                    );
                } else {
                    pub = new NovelaGrafica(
                            rs.getInt("id_publicacion"),
                            rs.getString("titulo"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            editorial,
                            rs.getString("tipo_tapa")
                    );
                }
                lista.add(pub);
            }
        }
        return lista;
    }

    // UPDATE
    public boolean actualizar(Publicacion pub) throws SQLException {
        String sql = "UPDATE publicacion SET titulo = ?, precio = ?, stock = ?, tipo_publicacion = ?, " +
                "numero_edicion = ?, tipo_tapa = ?, id_editorial = ? WHERE id_publicacion = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pub.getTitulo());
            ps.setDouble(2, pub.getPrecio());
            ps.setInt(3, pub.getStock());
            ps.setString(4, pub.getTipoPublicacion());

            if (pub instanceof ComicGrapa) {
                ps.setInt(5, ((ComicGrapa) pub).getNumeroEdicion());
                ps.setNull(6, Types.VARCHAR);
            } else if (pub instanceof NovelaGrafica) {
                ps.setNull(5, Types.INTEGER);
                ps.setString(6, ((NovelaGrafica) pub).getTipoTapa());
            }

            ps.setInt(7, pub.getEditorial().getIdEditorial());
            ps.setInt(8, pub.getIdPublicacion());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean eliminar(int idPublicacion) throws SQLException {
        String sql = "DELETE FROM publicacion WHERE id_publicacion = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPublicacion);
            return ps.executeUpdate() > 0;
        }
    }
}
