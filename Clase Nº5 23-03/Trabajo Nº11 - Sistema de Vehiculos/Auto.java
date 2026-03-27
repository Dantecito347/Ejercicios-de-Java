public class Auto extends Vehiculo {
    public Auto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public double calcularConsumo(double kmRecorridos) {
        return kmRecorridos / 12.0;
    }
}
