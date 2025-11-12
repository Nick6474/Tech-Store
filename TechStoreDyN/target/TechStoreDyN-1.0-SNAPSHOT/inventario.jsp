<%@page import="modelo.Usuario"%>
<%@page import="modelo.Gadget"%>
<%@page import="java.util.ArrayList"%>
<%@page import="modelo.Inventario"%>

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
    <title>TechStore | Inventario</title>
</head>
<body>
    <h1>Inventario de Gadgets - Bienvenido <%= usuario.getNombreUsuario() %> (<%= usuario.getRol() %>)</h1>

    <% 

    if ("ADMIN".equals(usuario.getRol())) { %>
        <p><a href="agregar.jsp">Agregar Nuevo Gadget</a></p>
    <% } %>
    
    <p><a href="ventas.jsp">Ir a Ventas</a></p>
    
    <hr>
    
    <h2>Productos Disponibles:</h2>
    
    <%
        ArrayList<Gadget> inventario = Inventario.obtenerInventario();
        
        if (inventario.isEmpty()) {
            out.println("<p>El inventario está vacío.</p>");
        } else {
            out.println("<ul>");
            for (Gadget g : inventario) {
                out.println("<li>" + g.mostrarInfo() + "</li>");
            }
            out.println("</ul>");
        }
    %>
</body>
</html>