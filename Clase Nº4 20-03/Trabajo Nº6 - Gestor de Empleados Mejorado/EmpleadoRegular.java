public class EmpleadoRegular implements Empleado, Bonificable, Imponible {
    private String nombre;
    private double salarioBase;

    public EmpleadoRegular(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double calcularSalario() { return salarioBase; }

    @Override
    public void mostrarInfo() {
        System.out.println("Empleado Regular: " + nombre);
    }

    @Override
    public double calcularBonificacion() { return salarioBase * 0.1; }

    @Override
    public double calcularImpuesto() { return salarioBase * 0.2; }
}
