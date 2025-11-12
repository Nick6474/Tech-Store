package Servlets;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import modelo.*; 

@WebServlet(name = "GadgetServlet", urlPatterns = {"/GadgetServlet"})
public class GadgetServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        
        String accion = request.getParameter("accion"); 
        
        if ("agregar".equals(accion)) {
            agregar(request, response);
        } else if ("vender".equals(accion)) {
            vender(request, response);
        }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if ("buscar".equals(accion)) {
            buscar(request, response);
        } else {
            response.sendRedirect("inventario.jsp"); 
        }
    }
    
private void agregar(HttpServletRequest request, HttpServletResponse response) 
    throws ServletException, IOException {
    
    String nombre = request.getParameter("nombre"); 
    String codigo = request.getParameter("codigo");
    
    String precioStr = request.getParameter("precio");
    double precio = (precioStr != null && !precioStr.trim().isEmpty()) ? Double.parseDouble(precioStr) : 0.0;
    
    String tipoGadget = request.getParameter("tipo");
    Gadget nuevoGadget = null;

    switch (tipoGadget) {
        case "TecladoGamer":
            String tipoSwitch = request.getParameter("tipoSwitch"); 
            nuevoGadget = new TecladoGamer(nombre, codigo, precio, tipoSwitch); 
            break;
            
        case "MouseGamer":
            String dpiStr = request.getParameter("dpi");
            int dpi = (dpiStr != null && !dpiStr.trim().isEmpty()) ? Integer.parseInt(dpiStr) : 0; 
            nuevoGadget = new MouseGamer(nombre, codigo, precio, dpi); 
            break;
            
        case "Tablet":
            String tamanoPantallaStr = request.getParameter("tamanoPantalla");
            double tamanoPantalla = (tamanoPantallaStr != null && !tamanoPantallaStr.trim().isEmpty()) 
                                    ? Double.parseDouble(tamanoPantallaStr) : 0.0;
            nuevoGadget = new Tablet(nombre, codigo, precio, tamanoPantalla);
            break;
            
        case "Cascos":
            boolean esInalambrico = request.getParameter("esInalambrico") != null;
            nuevoGadget = new Cascos(nombre, codigo, precio, esInalambrico);
            break;
            
        default:
            nuevoGadget = new Gadget(nombre, codigo, precio);
            break;
    }
    

    modelo.Inventario.agregarGadget(nuevoGadget);

    response.sendRedirect("inventario.jsp"); 
}
    
    private void buscar(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        
        String termino = request.getParameter("terminoBusqueda");
        
        Gadget encontrado = modelo.Inventario.buscarGadget(termino);
        
        request.setAttribute("gadgetEncontrado", encontrado);
        request.getRequestDispatcher("ventas.jsp").forward(request, response);
    }
    
    private void vender(HttpServletRequest request, HttpServletResponse response) 
    throws ServletException, IOException {
    

    String codigoAVender = request.getParameter("codigoVenta"); 

    if (codigoAVender == null || codigoAVender.trim().isEmpty()) {
        request.setAttribute("mensajeVenta", "Error: No se proporcionó ningún código de gadget para la venta.");
        request.getRequestDispatcher("ventas.jsp").forward(request, response);
        return; 
    }
    
    Gadget aVender = modelo.Inventario.buscarGadget(codigoAVender); 
    
    if (aVender != null && modelo.Inventario.venderGadget(aVender)) {
        request.setAttribute("mensajeVenta", "¡Venta de " + aVender.getNombre() + " realizada con éxito!");
    } else {
        request.setAttribute("mensajeVenta", "Error: Gadget no encontrado o no se pudo vender.");
    }
    
    request.getRequestDispatcher("ventas.jsp").forward(request, response);
}
}