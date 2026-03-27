import java.util.HashSet;

public class Evento {
    private String nombre;
    private String fecha;
    private String categoria;
    private HashSet<String> participantes; 

    public Evento(String nombre, String fecha, String categoria) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.categoria = categoria;
        this.participantes = new HashSet<>();
    }

    public String getNombre() { return nombre; }
    public String getFecha() { return fecha; }
    public String getCategoria() { return categoria; }
    public HashSet<String> getParticipantes() { return participantes; }

    public void agregarParticipante(String dni) {
        participantes.add(dni);
    }

    @Override
    public String toString() {
        return String.format("Evento: %s | Fecha: %s | Categoría: %s | Participantes: %d",
                nombre, fecha, categoria, participantes.size());
    }
}

