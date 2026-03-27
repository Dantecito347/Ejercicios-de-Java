public class Main {
    public static void main(String[] args) {
        Directorio dir = new Directorio();

        dir.agregarContacto(new Contacto("Ana", "12345", "Buenos Aires"));
        dir.agregarContacto(new Contacto("Luis", "67890", "Córdoba"));

        System.out.println("Contacto Ana: " + dir.buscarContacto("Ana"));

        System.out.println("Contactos en Córdoba:");
        dir.listarPorSede("Córdoba").forEach(System.out::println);

        dir.actualizarContacto("Luis", new Contacto("Luis", "99999", "Córdoba"));
        System.out.println("Luis actualizado: " + dir.buscarContacto("Luis"));

        dir.eliminarContacto("Ana");
        System.out.println("Después de eliminar Ana: " + dir.buscarContacto("Ana"));
    }
}
