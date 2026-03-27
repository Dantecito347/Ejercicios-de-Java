public class Carrito {
    private double monto;
    private DescuentoStrategy estrategia;

    public Carrito(double monto, DescuentoStrategy estrategia) {
        this.monto = monto;
        this.estrategia = estrategia;
    }

    public void aplicarDescuento() {
        double total = estrategia.aplicarDescuento(monto);
        System.out.println("Monto final con descuento: $" + total);
    }

    public static void main(String[] args) {
        Carrito c1 = new Carrito(1000, new DescuentoPorcentaje(10));
        c1.aplicarDescuento();

        Carrito c2 = new Carrito(500, new DescuentoMaximo(200));
        c2.aplicarDescuento();

        Carrito c3 = new Carrito(800, new DescuentoProgresivo(12));
        c3.aplicarDescuento();
    }
}
