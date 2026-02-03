package com.telep.dao;

import com.telep.config.DBConnection;
import com.telep.model.RegistroAnalista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RegistroAnalistaDAO {

    // INSERTAR REGISTRO
    
    public boolean insertar(RegistroAnalista r) {

        String sql = """
            INSERT INTO registros_analistas
            (id_usuario, cliente, campo_equipo, campo_modelo,
             campo_ram, campo_almacenamiento, campo_serial, campo_observaciones)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, r.getIdUsuario());
            ps.setString(2, r.getCliente());
            ps.setString(3, r.getEquipo());
            ps.setString(4, r.getModelo());
            ps.setString(5, r.getRam());
            ps.setString(6, r.getAlmacenamiento());
            ps.setString(7, r.getSerial());
            ps.setString(8, r.getObservaciones());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // LISTAR REGISTROS POR USUARIO
    
    public List<RegistroAnalista> listarPorUsuario(int idUsuario) {

        List<RegistroAnalista> lista = new ArrayList<>();

        String sql = """
            SELECT 
                id,
                id_usuario,
                cliente,
                campo_equipo,
                campo_modelo,
                campo_ram,
                campo_almacenamiento,
                campo_serial,
                campo_estado_revision,
                fecha_registro
            FROM registros_analistas
            WHERE id_usuario = ?
            ORDER BY fecha_registro DESC
        """;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                RegistroAnalista r = new RegistroAnalista();

                r.setId(rs.getInt("id"));
                r.setIdUsuario(rs.getInt("id_usuario"));
                r.setCliente(rs.getString("cliente"));
                r.setEquipo(rs.getString("campo_equipo"));
                r.setModelo(rs.getString("campo_modelo"));
                r.setRam(rs.getString("campo_ram"));
                r.setAlmacenamiento(rs.getString("campo_almacenamiento"));
                r.setSerial(rs.getString("campo_serial"));
                r.setEstadoRevision(rs.getString("campo_estado_revision"));
               
                r.setFechaRegistro(
                    rs.getTimestamp("fecha_registro").toLocalDateTime()
                );

                lista.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}