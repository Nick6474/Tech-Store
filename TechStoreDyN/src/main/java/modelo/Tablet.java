package modelo;

public class Tablet extends Gadget {
    private final double tamañoPantalla;

    public Tablet(String nombre, String codigo, double precio, double tamanoPantalla) {
        super(nombre, codigo, precio);
        this.tamañoPantalla = tamanoPantalla;
    }

    public double getTamanoPantalla() {
        return tamañoPantalla;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " | Tamaño Pantalla: " + tamañoPantalla + "'' (TABLET)";
    }
}
