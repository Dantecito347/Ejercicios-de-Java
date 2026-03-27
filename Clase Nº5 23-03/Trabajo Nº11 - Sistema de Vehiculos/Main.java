public class Main {
    public static void main(String[] args) {
        Vehiculo auto = new Auto("Toyota", "Corolla");
        Vehiculo moto = new Moto("Honda", "CBR");
        Vehiculo camion = new Camion("Volvo", "FH");

        double km = 100;

        System.out.println(auto + " consume " + auto.calcularConsumo(km) + " litros en " + km + " km.");
        System.out.println(moto + " consume " + moto.calcularConsumo(km) + " litros en " + km + " km.");
        System.out.println(camion + " consume " + camion.calcularConsumo(km) + " litros en " + km + " km.");
    }
}
