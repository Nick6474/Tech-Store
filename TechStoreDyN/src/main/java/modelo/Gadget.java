package modelo;

public class Gadget {
    private String nombre;
    private String codigo;
    private double precio;

   
    public Gadget(String nombre, String codigo, double precio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
    }

    
    public String getNombre() { return nombre; }
    public String getCodigo() { return codigo; }
    public double getPrecio() { return precio; }

    
    public String mostrarInfo() {
        return "Nombre: " + nombre + " | Código: " + codigo + " | Precio: $" + precio;
    }
}