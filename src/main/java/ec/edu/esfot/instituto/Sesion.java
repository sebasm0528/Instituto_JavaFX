package ec.edu.esfot.instituto;

import ec.edu.esfot.instituto.modelos.Usuario;

public class Sesion {

    private static Usuario usuarioActual;

    public static void iniciar(Usuario usuario) {
        usuarioActual = usuario;
    }

    public static void cerrar() {
        usuarioActual = null;
    }

    public static Usuario getUsuario() {
        return usuarioActual;
    }

    public static boolean esProfesor() {
        return usuarioActual != null && usuarioActual.getPerfil().equals("PROFESOR");
    }

    public static boolean esEstudiante() {
        return usuarioActual != null && usuarioActual.getPerfil().equals("ESTUDIANTE");
    }
}
