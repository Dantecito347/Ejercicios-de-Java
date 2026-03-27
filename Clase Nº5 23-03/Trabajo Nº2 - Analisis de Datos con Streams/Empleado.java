public class Empleado {
    private String nombre;
    private String departamento;
    private double salario;
    private int aniosExperiencia;

    public Empleado(String nombre, String departamento, double salario, int aniosExperiencia) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.salario = salario;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getNombre() { return nombre; }
    public String getDepartamento() { return departamento; }
    public double getSalario() { return salario; }
    public int getAniosExperiencia() { return aniosExperiencia; }

    @Override
    public String toString() {
        return nombre + " (" + departamento + ", $" + salario + ", " + aniosExperiencia + " años)";
    }
}
