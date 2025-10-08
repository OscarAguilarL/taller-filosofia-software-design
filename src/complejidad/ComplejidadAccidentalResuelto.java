package complejidad;

public class ComplejidadAccidentalResuelto {

    public enum TipoUsuario {
        ADMIN, CLIENTE, DESCONOCIDO
    }

    public String procesarUsuario(TipoUsuario tipoUsuario, boolean activo, int edad) {
        if (tipoUsuario == TipoUsuario.DESCONOCIDO) {
            return "Usuario desconocido";
        }

        String cadenaTipoUsuario = tipoUsuario.name().charAt(0) + tipoUsuario.name().substring(1).toLowerCase();

        if (!activo) {
            return cadenaTipoUsuario + " inactivo";
        }

        String estadoEdad = edad > 18 ? "mayor" : "menor";
        return cadenaTipoUsuario + " activo " + estadoEdad + " de edad";
    }
}
