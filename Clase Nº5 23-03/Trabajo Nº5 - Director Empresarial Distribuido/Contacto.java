public class Contacto {
    private String nombre;
    private String telefono;
    private String sede;

    public Contacto(String nombre, String telefono, String sede) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.sede = sede;
    }

    public String getNombre() { return nombre; }
    public String getSede() { return sede; }

    @Override
    public String toString() {
        return nombre + " (" + telefono + ", sede: " + sede + ")";
    }
}
