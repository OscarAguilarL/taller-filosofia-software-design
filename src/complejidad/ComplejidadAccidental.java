package complejidad;

public class ComplejidadAccidental {

    public String procesarUsuario(String tipoUsuario, boolean activo, int edad) {
        if (tipoUsuario.equals("ADMIN")) {
            if (activo) {
                if (edad > 18) {
                    return "Admin activo mayor de edad";
                } else {
                    return "Admin activo menor de edad";
                }
            } else {
                return "Admin inactivo";
            }
        } else if (tipoUsuario.equals("CLIENTE")) {
            if (activo) {
                if (edad > 18) {
                    return "Cliente activo mayor de edad";
                } else {
                    return "Cliente activo menor de edad";
                }
            } else {
                return "Cliente inactivo";
            }
        } else {
            return "Usuario desconocido";
        }
    }
}
