public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("001", "Laptop", 1200);
        Producto p2 = new Producto("002", "Mouse", 25);

        System.out.println("Total productos registrados: " + Producto.getContador());

        System.out.println("Reporte de inventario:");
        Producto.getInventario().forEach(System.out::println);
    }
}

