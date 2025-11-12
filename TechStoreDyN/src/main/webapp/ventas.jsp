<%@page import="modelo.Usuario"%>
<%@page import="modelo.Gadget"%>

<%
    Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
    
    if (usuario == null) {
        response.sendRedirect("index.jsp");
        return; 
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>TechStore | Ventas</title>
</head>
<body>
    <h1>Procesar Venta</h1>
    
    <p><a href="inventario.jsp">Ir a Inventario</a> | <a href="agregar.jsp">Volver a Agregar</a></p>
    
    <hr>
    
    <% 
        String mensaje = (String) request.getAttribute("mensajeVenta");
        if (mensaje != null) {
            out.println("<h2 style='color: blue;'>" + mensaje + "</h2>");
        }
    %>
    
    <form action="GadgetServlet" method="GET">
        <h3>Buscar producto a vender (por nombre o código)</h3>
        <input type="text" name="terminoBusqueda" required>
        <input type="hidden" name="accion" value="buscar">
        <button type="submit">BUSCAR</button>
    </form>
    
    <hr>

    <h2>Resultado de la búsqueda</h2>
    <% 
        Gadget g = (Gadget) request.getAttribute("gadgetEncontrado");
        
        if (g != null) {
            out.println("<p>Gadget Encontrado:</p>");
            out.println("<p style='color: green; font-weight: bold;'>" + g.mostrarInfo() + "</p>");
            out.println("<form action='GadgetServlet' method='POST'>");
            out.println("<input type='hidden' name='accion' value='vender'>");
            out.println("<input type='hidden' name='codigoVenta' value='" + g.getCodigo() + "'>");
            out.println("<button type='submit' style='background-color: red; color: white; padding: 10px;'>CONFIRMAR VENTA</button>");
            out.println("</form>");
        } else {
            out.println("<p>No se ha encontrado un gadget con ese término o no ha realizado una búsqueda.</p>");
        }
    %>
    
</body>
</html>