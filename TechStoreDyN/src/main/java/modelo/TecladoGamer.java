package modelo;

public class TecladoGamer extends Gadget {
    private String tipoSwitch;

    
    public TecladoGamer(String nombre, String codigo, double precio, String tipoSwitch) {
        super(nombre, codigo, precio); 
        this.tipoSwitch = tipoSwitch;
    }

    
    public String getTipoSwitch() { 
        return tipoSwitch; 
    }

   
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Tipo Switch: " + tipoSwitch + " (TECLADO)";
    }
}