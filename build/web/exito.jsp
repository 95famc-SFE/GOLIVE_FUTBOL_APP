<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Registro Exitoso - GolAPP</title>
        <style>
            body { font-family: Arial; text-align: center; padding-top: 100px; background-color: #f4f4f4; }
            .mensaje { 
                background-color: white;
                color: #ff0000; 
                border: 2px solid #ff0000; 
                display: inline-block; 
                padding: 30px; 
                border-radius: 15px; 
                box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            }
            .boton-contenedor {
                margin-top: 20px;
            }
            .enlace-boton { 
                display: block;
                color: #333; 
                text-decoration: none; 
                font-weight: bold; 
                margin: 10px 0;
                padding: 10px;
                border: 1px solid #ccc;
                border-radius: 5px;
                transition: 0.3s;
            }
            .enlace-boton:hover {
                background-color: #ff0000;
                color: white;
                border-color: #ff0000;
            }
            .destacado {
                background-color: #ffe6e6;
            }
        </style>
    </head>
    <body>
        <div class="mensaje">
            <div style="font-size: 50px;">🦁</div>
            <h2>¡LOGRO CARDENAL!</h2>
            <p>El equipo ha sido codificado y registrado exitosamente en la base de datos.</p>
            
            <div class="boton-contenedor">
                <!-- Opción 1: Volver a registrar -->
                <a href="index.jsp" class="enlace-boton">Registrar otro equipo</a>
                
                <!-- Opción 2: Ver la lista (Esta es la que usarás para el pantallazo de la evidencia) -->
                <a href="EquipoServlet" class="enlace-boton destacado">Ver lista de equipos registrados</a>
            </div>
        </div>
    </body>
</html>