public class DescuentoProgresivo implements DescuentoStrategy {
    private int cantidad;

    public DescuentoProgresivo(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public double aplicarDescuento(double monto) {
        if (cantidad > 10) return monto * 0.8;
        if (cantidad > 5) return monto * 0.9; 
        return monto;
    }
}
