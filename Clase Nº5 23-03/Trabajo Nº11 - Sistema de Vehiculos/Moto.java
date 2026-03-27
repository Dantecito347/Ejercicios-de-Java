public class Moto extends Vehiculo {
    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public double calcularConsumo(double kmRecorridos) {
        return kmRecorridos / 25.0;
    }
}
