package com.golive.controlador;

import com.golive.modelo.Equipo;
import java.io.IOException;
import java.util.List; // Importante para la lista
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "EquipoServlet", urlPatterns = {"/EquipoServlet"})
public class EquipoServlet extends HttpServlet {

    // Instancia del DAO para usarla en ambos métodos
    private EquipoDAO dao = new EquipoDAO();

    /**
     * MÉTODO GET: Se activa cuando entras a la URL o refrescas la página.
     * Sirve para CARGAR LA TABLA de equipos en la web.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Obtenemos la lista desde la base de datos
        List<Equipo> lista = dao.listarEquipos();
        
        // 2. Colocamos la lista en el request para que el JSP la vea
        request.setAttribute("equiposParaLaWeb", lista);
        
        // 3. Enviamos el flujo al archivo JSP de la tabla
        request.getRequestDispatcher("listaEquipos.jsp").forward(request, response);
    }

    /**
     * MÉTODO POST: Se activa cuando haces clic en "Registrar" en el formulario.
     * Sirve para GUARDAR un nuevo equipo.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Atrapamos los datos del formulario (Asegúrate que los 'name' coincidan en tu HTML)
        String nombre = request.getParameter("txtNombre");
        String entrenador = request.getParameter("txtEntrenador");
        String logo = request.getParameter("txtLogo");

        // 2. Creamos el objeto Equipo con los datos capturados
        Equipo nuevoEquipo = new Equipo();
        nuevoEquipo.setNombre(nombre);
        nuevoEquipo.setEntrenador(entrenador);
        nuevoEquipo.setLogo_url(logo);

        // 3. Llamamos al DAO para insertar en MySQL
        boolean exito = dao.insertarEquipo(nuevoEquipo);

        // 4. Redirección según el resultado
        if (exito) {
            // Si guarda bien, lo mandamos a ver la lista actualizada de una vez
            response.sendRedirect("EquipoServlet"); 
        } else {
            // Si algo falla, mostramos el error
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<h1>Error al guardar en la base de datos</h1>");
            response.getWriter().println("<p>Verifica la conexión a MySQL.</p>");
            response.getWriter().println("<a href='index.jsp'>Volver al formulario</a>");
        }
    }
}