public class Tarea {
    private String descripcion;
    private String estado;
    private int prioridad;

    public Tarea(String descripcion, String estado, int prioridad) {
        this.descripcion = descripcion;
        this.estado = estado;
        this.prioridad = prioridad;
    }

    public String getEstado() { return estado; }
    public int getPrioridad() { return prioridad; }
    public void setEstado(String nuevoEstado) { this.estado = nuevoEstado; }

    @Override
    public String toString() {
        return descripcion + " [" + estado + ", prioridad " + prioridad + "]";
    }
}
