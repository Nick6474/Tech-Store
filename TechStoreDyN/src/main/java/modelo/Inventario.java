package modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Inventario {
    
    private static final String ARCHIVO_INVENTARIO = "inventario_gadgets.txt";
    private static ArrayList<Gadget> inventario = new ArrayList<>();

    static {
        cargarInventario(); 
    }

    public static ArrayList<Gadget> obtenerInventario() {
        return inventario;
    }

    public static void agregarGadget(Gadget g) {
        inventario.add(g);
        guardarInventario();
    }

    public static Gadget buscarGadget(String termino) {
        for (Gadget g : inventario) {
            if (g.getCodigo().equalsIgnoreCase(termino) || g.getNombre().toLowerCase().contains(termino.toLowerCase())) {
                return g;
            }
        }
        return null;
    }

    public static boolean venderGadget(Gadget g) {
        boolean vendido = inventario.remove(g);
        if (vendido) {
            guardarInventario();
        }
        return vendido;
    }

    private static void guardarInventario() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_INVENTARIO))) {
            for (Gadget g : inventario) {
                writer.write(serializarGadget(g));
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar el inventario: " + e.getMessage());
        }
    }

    private static void cargarInventario() {
        inventario.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_INVENTARIO))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                Gadget g = deserializarGadget(linea);
                if (g != null) {
                    inventario.add(g);
                }
            }
        } catch (IOException e) {
            System.out.println("Archivo de inventario no encontrado o error de lectura. Se inicia desde 0.");
        }
    }

    private static String serializarGadget(Gadget g) {
        String data = g.getNombre() + "|" + g.getCodigo() + "|" + g.getPrecio();
        
        if (g instanceof TecladoGamer) {
            TecladoGamer tg = (TecladoGamer) g;
            return "TecladoGamer|" + data + "|" + tg.getTipoSwitch();
        } else if (g instanceof MouseGamer) {
            MouseGamer mg = (MouseGamer) g;
            return "MouseGamer|" + data + "|" + mg.getDPI();
        } else if (g instanceof Tablet) {
            Tablet t = (Tablet) g;
            return "Tablet|" + data + "|" + t.getTamanoPantalla();
        } else if (g instanceof Cascos) {
            Cascos c = (Cascos) g;
            return "Cascos|" + data + "|" + c.isEsInalambrico();
        } else {
            return "Gadget|" + data;
        }
    }

    private static Gadget deserializarGadget(String linea) {
        try {
            String[] partes = linea.split("\\|");
            String tipo = partes[0];
            String nombre = partes[1];
            String codigo = partes[2];
            double precio = Double.parseDouble(partes[3]);

            switch (tipo) {
                case "TecladoGamer":
                    String tipoSwitch = partes[4];
                    return new TecladoGamer(nombre, codigo, precio, tipoSwitch);
                case "MouseGamer":
                    int dpi = Integer.parseInt(partes[4]);
                    return new MouseGamer(nombre, codigo, precio, dpi);
                case "Tablet":
                    double tamanoPantalla = Double.parseDouble(partes[4]);
                    return new Tablet(nombre, codigo, precio, tamanoPantalla);
                case "Cascos":
                    boolean esInalambrico = Boolean.parseBoolean(partes[4]);
                    return new Cascos(nombre, codigo, precio, esInalambrico);
                default:
                    return new Gadget(nombre, codigo, precio);
            }
        } catch (Exception e) {
            System.err.println("Error al deserializar la línea: " + linea + ". " + e.getMessage());
            return null;
        }
    }
}