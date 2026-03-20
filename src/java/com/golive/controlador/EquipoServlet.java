package com.golive.controlador;

import com.golive.modelo.Equipo;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "EquipoServlet", urlPatterns = {"/EquipoServlet"})
public class EquipoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Atrapamos los datos del formulario de Santa Fe
        String nombre = request.getParameter("txtNombre");
        String entrenador = request.getParameter("txtEntrenador");
        String logo = request.getParameter("txtLogo");

        // 2. Creamos el objeto Equipo
        Equipo equipoCardenal = new Equipo();
        equipoCardenal.setNombre(nombre);
        equipoCardenal.setEntrenador(entrenador);
        equipoCardenal.setLogo_url(logo);

        // 3. LLAMADO AL DAO PARA GUARDAR EN BASE DE DATOS
        EquipoDAO dao = new EquipoDAO();
        boolean exito = dao.insertarEquipo(equipoCardenal);

        // 4. Redirección según el resultado
        if (exito) {
            // Si guardó bien, vamos a la página del León triunfante
            response.sendRedirect("exito.jsp");
        } else {
            // Si algo falló (ej: base de datos apagada), mostramos error
            response.getWriter().println("<h1>Error al guardar el equipo en MySQL</h1>");
            response.getWriter().println("<a href='index.jsp'>Volver a intentarlo</a>");
        }
    }
}