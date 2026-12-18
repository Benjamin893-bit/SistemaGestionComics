package org.example.dao;

import org.example.config.ConexionDB;
import org.example.modelo.Editorial;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EditorialDAO {

    public List<Editorial> listarTodas() throws SQLException {
        List<Editorial> lista = new ArrayList<>();
        String sql = "SELECT id_editorial, nombre, pais FROM editorial ORDER BY nombre ASC";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Editorial ed = new Editorial(
                        rs.getInt("id_editorial"),
                        rs.getString("nombre"),
                        rs.getString("pais")
                );
                lista.add(ed);
            }
        }
        return lista;
    }

    public boolean insertar(Editorial editorial) throws SQLException {
        String sql = "INSERT INTO editorial (nombre, pais) VALUES (?, ?)";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, editorial.getNombre());
            ps.setString(2, editorial.getPais());
            return ps.executeUpdate() > 0;
        }
    }
}
