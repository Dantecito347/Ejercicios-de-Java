public class EmpleadoComision implements Empleado, Bonificable {
    private String nombre;
    private double salarioBase;
    private double ventas;
    private double porcentajeComision;

    public EmpleadoComision(String nombre, double salarioBase, double ventas, double porcentajeComision) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.ventas = ventas;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double calcularSalario() {
        return salarioBase + (ventas * porcentajeComision / 100);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Empleado Comisión: " + nombre);
    }

    @Override
    public double calcularBonificacion() {
        return ventas * 0.05; 
    }
}
