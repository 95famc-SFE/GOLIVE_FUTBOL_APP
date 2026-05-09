<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>GoLive - Transmisión en Vivo</title>
        <style>
            body { font-family: 'Arial', sans-serif; background-color: #f4f4f4; text-align: center; padding-top: 50px; }
            .contenedor-vivo { background: white; padding: 20px; border-radius: 15px; box-shadow: 0 4px 15px rgba(0,0,0,0.2); display: inline-block; border-top: 10px solid #ff0000; }
            h1 { color: #ff0000; }
            .status { color: green; font-weight: bold; margin-bottom: 15px; }
            video { border-radius: 10px; background: black; }
        </style>
    </head>
    <body>
        <div class="contenedor-vivo">
            <h1>🦁 Cardenales Sur TV - En Vivo</h1>
            <p class="status">● SEÑAL EN DIRECTO - CALIDAD HD</p>
            
            <video width="640" height="360" controls>
                <source src="MVI_2451.MOV" type="video/mp4">
                Tu navegador no soporta el video.
            </video>
            
            <br><br>
            <a href="index.jsp" style="color: #ff0000; text-decoration: none;">← Volver al inicio</a>
        </div>
    </body>
</html>