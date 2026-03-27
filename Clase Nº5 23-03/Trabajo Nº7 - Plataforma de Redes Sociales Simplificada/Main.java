public class Main {
    public static void main(String[] args) {
        RedSocial red = new RedSocial();

        red.registrarUsuario("Ana");
        red.registrarUsuario("Luis");
        red.registrarUsuario("María");

        red.conectarUsuarios("Ana", "Luis");
        red.conectarUsuarios("Ana", "María");

        Usuario ana = red.buscarUsuario("Ana");
        System.out.println(ana);

        System.out.println("¿Ana y Luis son amigos? " + ana.esAmigoDe(red.buscarUsuario("Luis")));

        red.estadisticas();
    }
}


