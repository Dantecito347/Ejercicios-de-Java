public class Usuario {
    private static int contador = 0;
    private int id;
    private String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.id = ++contador;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    public static int getTotalUsuarios() {
        return contador;
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombre='" + nombre + "'}";
    }
}
