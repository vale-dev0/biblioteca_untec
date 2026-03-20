package com.biblioteca_untec.dao;

import com.biblioteca_untec.model.Prestamo;
import com.biblioteca_untec.util.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO {

    public boolean registrarPrestamo(Prestamo prestamo) {
        String sql = "INSERT INTO prestamos (usuario_id, libro_id, fecha_prestamo, fecha_devolucion, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = ConexionDB.getInstancia().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, prestamo.getUsuarioId());
            statement.setInt(2, prestamo.getLibroId());
            statement.setDate(3, prestamo.getFechaPrestamo());
            statement.setDate(4, prestamo.getFechaDevolucion());
            statement.setString(5, prestamo.getEstado());

            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Prestamo> listarPrestamos() {
        List<Prestamo> prestamos = new ArrayList<Prestamo>();
        String sql = "SELECT id, usuario_id, libro_id, fecha_prestamo, fecha_devolucion, estado FROM prestamos";

        try (Connection connection = ConexionDB.getInstancia().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Prestamo prestamo = new Prestamo();
                prestamo.setId(resultSet.getInt("id"));
                prestamo.setUsuarioId(resultSet.getInt("usuario_id"));
                prestamo.setLibroId(resultSet.getInt("libro_id"));
                prestamo.setFechaPrestamo(resultSet.getDate("fecha_prestamo"));
                prestamo.setFechaDevolucion(resultSet.getDate("fecha_devolucion"));
                prestamo.setEstado(resultSet.getString("estado"));
                prestamos.add(prestamo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return prestamos;
    }
}
