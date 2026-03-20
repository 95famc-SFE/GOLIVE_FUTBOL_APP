package com.golive.controlador;

import com.golive.modelo.Equipo;
import com.golive.persistencia.ConexionDB;
import java.sql.*;

public class EquipoDAO {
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
}