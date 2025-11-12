<%@page import="modelo.Usuario"%>
<%

    Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
    
    if (usuario == null) {
        response.sendRedirect("index.jsp");
        return; 
    }

    if (!"ADMIN".equals(usuario.getRol())) {
        response.sendRedirect("inventario.jsp"); 
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>TechStore | Agregar Producto</title>
    
    <script>
        // Función JavaScript para mostrar/ocultar campos específicos
        function mostrarOpciones() {
            var tipo = document.getElementById("tipo").value;
            document.getElementById("opcionesTeclado").style.display = 'none';
            document.getElementById("opcionesMouse").style.display = 'none';
            document.getElementById("opcionesTablet").style.display = 'none';
            document.getElementById("opcionesCascos").style.display = 'none';

            if (tipo === "TecladoGamer") {
                document.getElementById("opcionesTeclado").style.display = 'block';
            } else if (tipo === "MouseGamer") {
                document.getElementById("opcionesMouse").style.display = 'block';
            } else if (tipo === "Tablet") {
                document.getElementById("opcionesTablet").style.display = 'block';
            } else if (tipo === "Cascos") {
                document.getElementById("opcionesCascos").style.display = 'block';
            }
        }
    </script>
</head>
<body onload="mostrarOpciones()">
    <h1>Agregar Nuevo Gadget</h1>
    
    <p><a href="inventario.jsp">Ir a Inventario</a> | <a href="ventas.jsp">Ir a Ventas</a></p>
    
    <hr>
    
    <form action="GadgetServlet" method="POST">
        <input type="hidden" name="accion" value="agregar">
        
        <label for="nombre">Nombre:</label>
        <input type="text" id="nombre" name="nombre" required><br><br>
        
        <label for="codigo">Código (Único):</label>
        <input type="text" id="codigo" name="codigo" required><br><br>
        
        <label for="precio">Precio:</label>
        <input type="number" id="precio" name="precio" step="0.01" required><br><br>
        
        <label for="tipo">Tipo de Gadget:</label>
        <select id="tipo" name="tipo" onchange="mostrarOpciones()">
            <option value="TecladoGamer">Teclado Gamer</option>
            <option value="MouseGamer">Mouse Gamer</option>
            <option value="Tablet">Tablet</option>
            <option value="Cascos">Cascos</option>
        </select>
        <br><br>
        
        <div id="opcionesTeclado" style="display: none;">
            <label for="tipoSwitch">Tipo de Switch:</label>
            <input type="text" id="tipoSwitch" name="tipoSwitch">
            <br><br>
        </div>
        
        <div id="opcionesMouse" style="display: none;">
            <label for="dpi">DPI (Resolución):</label>
            <input type="number" id="dpi" name="dpi">
            <br><br>
        </div>
        
        <div id="opcionesTablet" style="display: none;">
            <label for="tamanoPantalla">Tamaño Pantalla (pulgadas):</label>
            <input type="number" id="tamanoPantalla" name="tamanoPantalla" step="0.1">
            <br><br>
        </div>
        
        <div id="opcionesCascos" style="display: none;">
            <label for="esInalambrico">Es Inalámbrico:</label>
            <input type="checkbox" id="esInalambrico" name="esInalambrico" value="true">
            <br><br>
        </div>
        
        <button type="submit">Agregar Gadget</button>
    </form>
</body>
</html>