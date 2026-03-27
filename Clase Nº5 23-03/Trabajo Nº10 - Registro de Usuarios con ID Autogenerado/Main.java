public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("Ana");
        Usuario u2 = new Usuario("Luis");
        Usuario u3 = new Usuario("María");

        System.out.println(u1);
        System.out.println(u2);
        System.out.println(u3);

        System.out.println("Total de usuarios creados: " + Usuario.getTotalUsuarios());
    }
}
