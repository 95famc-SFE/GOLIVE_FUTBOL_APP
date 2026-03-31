<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.golive.modelo.Equipo"%>
<!DOCTYPE html>
<html>
    <head>
        <title>GoLive - Equipos Registrados</title>
        <style>
            body { font-family: Arial; background-color: #f4f4f4; padding: 40px; }
            .container { background: white; padding: 30px; border-radius: 15px; border-top: 10px solid #ff0000; box-shadow: 0 4px 15px rgba(0,0,0,0.1); max-width: 900px; margin: auto; }
            h1 { color: #ff0000; text-align: center; }
            table { width: 100%; border-collapse: collapse; margin-top: 20px; }
            th { background-color: #333; color: white; padding: 12px; text-align: left; }
            td { padding: 12px; border-bottom: 1px solid #ddd; }
            tr:hover { background-color: #fff1f1; }
            .escudo-img { width: 40px; height: 40px; object-fit: contain; border-radius: 5px; }
            .btn-volver { display: inline-block; margin-top: 20px; color: #ff0000; text-decoration: none; font-weight: bold; }
        </style>
    </head>
    <body>
        <div class="container">
            <h1>🦁 Equipos Registrados - GolAPP</h1>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre del Equipo</th>
                        <th>Director Técnico</th>
                        <th>Escudo</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        // Recuperamos la lista que envió el Servlet
                        List<Equipo> lista = (List<Equipo>) request.getAttribute("equiposParaLaWeb");
                        
                        if (lista != null && !lista.isEmpty()) {
                            for (Equipo e : lista) {
                    %>
                        <tr>
                            <td><%= e.getId_equipo() %></td>
                            <td><strong><%= e.getNombre() %></strong></td>
                            <td><%= e.getEntrenador() %></td>
                            <td>
                                <% if (e.getLogo_url() != null && !e.getLogo_url().isEmpty()) { %>
                                    <img src="<%= e.getLogo_url() %>" class="escudo-img" alt="Logo">
                                <% } else { %>
                                    <span>Sin logo</span>
                                <% } %>
                            </td>
                        </tr>
                    <%      
                            }
                        } else { 
                    %>
                        <tr>
                            <td colspan="4" style="text-align: center;">No hay equipos registrados todavía.</td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
            <br>
            <a href="index.jsp" class="btn-volver">← Registrar otro equipo</a>
        </div>
    </body>
</html>