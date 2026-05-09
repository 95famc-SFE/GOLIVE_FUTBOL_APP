<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>GoLive - Registro Cardenal</title>
        <style>
            body { font-family: 'Arial'; background-color: #f4f4f4; display: flex; flex-direction: column; align-items: center; padding-top: 50px; }
            .card { background: white; padding: 25px; border-radius: 15px; border-top: 10px solid #ff0000; box-shadow: 0 4px 15px rgba(0,0,0,0.2); width: 350px; margin-bottom: 20px; }
            h1 { color: #ff0000; text-align: center; margin-bottom: 20px; }
            label { font-weight: bold; color: #333; }
            input { width: 100%; padding: 10px; margin: 8px 0 20px 0; border: 1px solid #ccc; border-radius: 5px; box-sizing: border-box; }
            button { background-color: #ff0000; color: white; width: 100%; padding: 12px; border: none; border-radius: 5px; cursor: pointer; font-weight: bold; font-size: 16px; }
            button:hover { background-color: #cc0000; }
            .escudo { text-align: center; font-size: 40px; }
            
            /* Estilo para el botón de transmisiones */
            .btn-streaming {
                display: block;
                text-align: center;
                background-color: #333;
                color: white;
                text-decoration: none;
                padding: 12px;
                border-radius: 5px;
                font-weight: bold;
                transition: 0.3s;
            }
            .btn-streaming:hover {
                background-color: #000;
                transform: scale(1.05);
            }
        </style>
    </head>
    <body>
        <div class="card">
            <div class="escudo">🦁</div>
            <h1>Registro de Equipo</h1>
            <form action="EquipoServlet" method="POST">
                <label>Nombre del Equipo:</label>
                <input type="text" name="txtNombre" required placeholder="Ej: Independiente Santa Fe">
                
                <label>Director Técnico:</label>
                <input type="text" name="txtEntrenador" required placeholder="Ej: Pablo Repetto">
                
                <label>URL del Escudo:</label>
                <input type="text" name="txtLogo" placeholder="https://url-del-escudo.png">
                
                <button type="submit">GUARDAR EN EL SISTEMA</button>
            </form>
            
            <hr style="margin: 20px 0; border: 0; border-top: 1px solid #eee;">
            
            <a href="transmisiones.jsp" class="btn-streaming">
                📺 VER TRANSMISIONES EN VIVO
            </a>
        </div>
        
        <p style="color: #666; font-size: 0.8em;">GOLIVE WEB APP - 2026</p>
    </body>
</html>