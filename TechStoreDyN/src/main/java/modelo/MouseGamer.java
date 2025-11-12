package modelo;

public class MouseGamer extends Gadget {
    private int dpi;
  
    public MouseGamer(String nombre, String codigo, double precio, int dpi) {
        super(nombre, codigo, precio); 
        this.dpi = dpi;
    }

    public int getDPI() { 
        return dpi; 
    }
   
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | DPI: " + dpi + " (MOUSE)";
    }
}