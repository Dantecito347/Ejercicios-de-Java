import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Laptop", 1200.00, "Electrónica"));
        productos.add(new Producto("Mouse", 25.50, "Accesorios"));
        productos.add(new Producto("Teclado", 75.00, "Accesorios"));
        productos.add(new Producto("Monitor", 299.99, "Electrónica"));

        Collections.sort(productos, Comparator.comparing(Producto::getPrecio));
        System.out.println("Ordenados por precio: " + productos);

        Collections.sort(productos, Comparator.comparing(Producto::getNombre));
        System.out.println("Ordenados por nombre: " + productos);
        
        Collections.sort(productos, Comparator.comparing(Producto::getCategoria).thenComparing(Producto::getPrecio));
        System.out.println("Ordenados por categoría y precio: " + productos);
    }
}