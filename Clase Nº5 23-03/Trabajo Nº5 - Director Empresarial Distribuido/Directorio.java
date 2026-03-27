import java.util.*;

public class Directorio {
    private Map<String, Contacto> contactos = new HashMap<>();

    public void agregarContacto(Contacto c) {
        contactos.put(c.getNombre(), c);
    }

    public Contacto buscarContacto(String nombre) {
        return contactos.get(nombre);
    }

    public void eliminarContacto(String nombre) {
        contactos.remove(nombre);
    }

    public void actualizarContacto(String nombre, Contacto nuevo) {
        contactos.put(nombre, nuevo);
    }

    public List<Contacto> listarPorSede(String sede) {
        return contactos.values().stream()
            .filter(c -> sede.equals(c.getSede()))
            .toList();
    }
}
