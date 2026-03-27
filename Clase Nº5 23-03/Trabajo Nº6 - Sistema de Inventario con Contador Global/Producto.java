import java.util.*;

public class Producto {
    private static int contador = 0;
    private static List<Producto> inventario = new ArrayList<>();

    private String codigo;
    private String nombre;
    private double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        contador++;
        inventario.add(this);
    }

    public static int getContador() {
        return contador;
    }

    public static List<Producto> getInventario() {
        return inventario;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " ($" + precio + ")";
    }
}

