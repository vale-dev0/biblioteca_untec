package com.biblioteca_untec.dao;

import com.biblioteca_untec.model.Libro;
import com.biblioteca_untec.util.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    public List<Libro> listarLibros() {
        List<Libro> libros = new ArrayList<Libro>();
        String sql = "SELECT id, titulo, autor, categoria, disponible FROM libros";

        try (Connection connection = ConexionDB.getInstancia().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Libro libro = new Libro();
                libro.setId(resultSet.getInt("id"));
                libro.setTitulo(resultSet.getString("titulo"));
                libro.setAutor(resultSet.getString("autor"));
                libro.setCategoria(resultSet.getString("categoria"));
                libro.setDisponible(resultSet.getBoolean("disponible"));
                libros.add(libro);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libros;
    }

    public Libro buscarPorId(int id) {
        String sql = "SELECT id, titulo, autor, categoria, disponible FROM libros WHERE id = ?";

        try (Connection connection = ConexionDB.getInstancia().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Libro libro = new Libro();
                    libro.setId(resultSet.getInt("id"));
                    libro.setTitulo(resultSet.getString("titulo"));
                    libro.setAutor(resultSet.getString("autor"));
                    libro.setCategoria(resultSet.getString("categoria"));
                    libro.setDisponible(resultSet.getBoolean("disponible"));
                    return libro;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
