public class Main {
    public static void main(String[] args) {
        SistemaUsuarios sistema = new SistemaUsuarios();

        //Agregar Usuarios
        sistema.AgregarUsuario(new Usuario("44831662", "Dante", "dantecoz18@gmail.com", "2922450441"));
        sistema.AgregarUsuario(new Usuario("44831661", "Roman", "romanlo@outlook.com", "2923478123"));
    

    //Buscar Usuario
    Usuario Encontrado = sistema.BuscarPorDni("44831662");
    if (Encontrado != null) {
        System.out.println("Usuario encontrado: " + Encontrado.getNombre());
    } else {
        System.out.println("Usuario no encontrado.");
    }

    //Listar Usuarios
    System.out.println("Lista de Usuarios:");
    sistema.ListarUsuarios();

    // Actualizar usuario
    sistema.ActualizarUsuario("44831662", new Usuario("44831662", "Dante", "dantecoz18@gmail.com", "2922450441"));
    System.out.println("\nDespués de actualizar:");
    sistema.ListarUsuarios();

    // Eliminar usuario
    sistema.EliminarUsuario("44831662");
    System.out.println("\nDespués de eliminar:");
    sistema.ListarUsuarios();
    }    
}