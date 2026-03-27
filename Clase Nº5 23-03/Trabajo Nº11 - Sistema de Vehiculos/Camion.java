public class Camion extends Vehiculo {
    public Camion(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public double calcularConsumo(double kmRecorridos) {
        return kmRecorridos / 5.0;
    }
}
