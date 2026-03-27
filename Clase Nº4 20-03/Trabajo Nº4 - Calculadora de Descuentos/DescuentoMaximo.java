public class DescuentoMaximo implements DescuentoStrategy {
    private double maximo;

    public DescuentoMaximo(double maximo) {
        this.maximo = maximo;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto - Math.min(monto, maximo);
    }
}
