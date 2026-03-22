package com.golive.controlador;

import com.golive.modelo.Equipo;
import com.golive.persistencia.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {

    // 1. INSERTAR (Ya lo tenías, lo dejamos igual)
    public boolean insertarEquipo(Equipo equipo) {
        String sql = "INSERT INTO equipo (nombre, entrenador, logo_url, FK_id_torneo, FK_id_usuario_manager) VALUES (?, ?, ?, 1, 1)";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, equipo.getNombre());
            ps.setString(2, equipo.getEntrenador());
            ps.setString(3, equipo.getLogo_url());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. LISTAR (Para mostrar los equipos en una tabla)
    public List<Equipo> listarEquipos() {
        List<Equipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipo";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Equipo e = new Equipo();
                e.setId_equipo(rs.getInt("id_equipo"));
                e.setNombre(rs.getString("nombre"));
                e.setEntrenador(rs.getString("entrenador"));
                e.setLogo_url(rs.getString("logo_url"));
                lista.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // 3. ACTUALIZAR (Lo que pidió la instructora Diana)
    public boolean actualizarEquipo(Equipo equipo) {
        String sql = "UPDATE equipo SET nombre = ?, entrenador = ?, logo_url = ? WHERE id_equipo = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, equipo.getNombre());
            ps.setString(2, equipo.getEntrenador());
            ps.setString(3, equipo.getLogo_url());
            ps.setInt(4, equipo.getId_equipo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. ELIMINAR (Lo que también pidió la instructora)
    public boolean eliminarEquipo(int id) {
        String sql = "DELETE FROM equipo WHERE id_equipo = ?";
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}