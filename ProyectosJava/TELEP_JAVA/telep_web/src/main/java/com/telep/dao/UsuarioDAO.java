package com.telep.dao;

import com.telep.config.DBConnection;
import com.telep.model.Usuario;
import com.telep.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // INSERTAR
    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (usuario, nombre_completo, correo, password_hash, rol_id, estado) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, u.getUsuario());
            ps.setString(2, u.getNombreCompleto());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getPasswordHash());
            ps.setInt(5, u.getRolId());
            ps.setString(6, u.getEstado());
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // LOGIN
    public Usuario login(String usuario, String passwordPlano) {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND estado = 'activo'";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, usuario);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashBD = rs.getString("password_hash");

                if (PasswordUtil.checkPassword(passwordPlano, hashBD)) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setUsuario(rs.getString("usuario"));
                    u.setNombreCompleto(rs.getString("nombre_completo"));
                    u.setCorreo(rs.getString("correo"));
                    u.setRolId(rs.getInt("rol_id"));
                    u.setEstado(rs.getString("estado"));
                    return u;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR COMPLETO
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = """
            SELECT 
                u.id,
                u.usuario,
                u.nombre_completo,
                u.correo,
                u.rol_id,
                CASE 
                    WHEN u.rol_id = 1 THEN 'Administrador'
                    WHEN u.rol_id = 2 THEN 'Analista'
                    ELSE 'Desconocido'
                END AS rol,
                u.estado
            FROM usuarios u
            ORDER BY u.id
        """;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setNombreCompleto(rs.getString("nombre_completo"));
                u.setCorreo(rs.getString("correo"));
                u.setRolId(rs.getInt("rol_id"));
                u.setRol(rs.getString("rol"));
                u.setEstado(rs.getString("estado"));
                lista.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // CAMBIAR ESTADO
    public void cambiarEstado(int id, String estado) {
        String sql = "UPDATE usuarios SET estado = ? WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, estado);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ACTUALIZAR
public boolean actualizar(Usuario u) {

    String sql = "UPDATE usuarios SET nombre_completo=?, correo=?, rol_id=? WHERE id=?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setString(1, u.getNombreCompleto());
        ps.setString(2, u.getCorreo());
        ps.setInt(3, u.getRolId());
        ps.setInt(4, u.getId());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

// ELIMINAR
    public void eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
