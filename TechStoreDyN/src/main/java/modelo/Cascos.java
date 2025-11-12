package modelo;

public class Cascos extends Gadget {
    private boolean esInalambrico;

    public Cascos(String nombre, String codigo, double precio, boolean esInalambrico) {
        super(nombre, codigo, precio);
        this.esInalambrico = esInalambrico;
    }

    public boolean isEsInalambrico() { 
        return esInalambrico;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Inalambrico: " + (esInalambrico ? "Sí" : "No") + " (CASCOS)";
    }
}