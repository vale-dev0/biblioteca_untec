package com.biblioteca_untec.dao;

import com.biblioteca_untec.model.Usuario;
import com.biblioteca_untec.util.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public Usuario validarLogin(String correo, String clave) {
        String sql = "SELECT id, nombre, correo, clave, rol FROM usuarios WHERE correo = ? AND clave = ?";

        try (Connection connection = ConexionDB.getInstancia().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, correo);
            statement.setString(2, clave);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(resultSet.getInt("id"));
                    usuario.setNombre(resultSet.getString("nombre"));
                    usuario.setCorreo(resultSet.getString("correo"));
                    usuario.setClave(resultSet.getString("clave"));
                    usuario.setRol(resultSet.getString("rol"));
                    return usuario;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<Usuario>();
        String sql = "SELECT id, nombre, correo, clave, rol FROM usuarios";

        try (Connection connection = ConexionDB.getInstancia().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(resultSet.getInt("id"));
                usuario.setNombre(resultSet.getString("nombre"));
                usuario.setCorreo(resultSet.getString("correo"));
                usuario.setClave(resultSet.getString("clave"));
                usuario.setRol(resultSet.getString("rol"));
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }
}
