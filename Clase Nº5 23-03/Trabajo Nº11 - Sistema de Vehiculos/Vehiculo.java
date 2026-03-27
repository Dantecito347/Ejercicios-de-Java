public abstract class Vehiculo {
    private String marca;
    private String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }

    public abstract double calcularConsumo(double kmRecorridos);

    @Override
    public String toString() {
        return marca + " " + modelo;
    }
}
