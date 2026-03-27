public class EmpleadoHoras implements Empleado, Imponible {
    private String nombre;
    private int horasTrabajadas;
    private double tarifaHora;

    public EmpleadoHoras(String nombre, int horasTrabajadas, double tarifaHora) {
        this.nombre = nombre;
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaHora;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Empleado por Horas: " + nombre);
    }

    @Override
    public double calcularImpuesto() {
        return calcularSalario() * 0.15;
    }
}
