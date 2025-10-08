package interfacesclaras;

import java.util.List;

public interface UsuarioDAO {

    // Métodos con nombres poco claros o inconsistentes
    void guardarUsuario(Usuario u);

    Usuario getOne(int codigo);

    @SuppressWarnings("rawtypes")
    List getAll();

    void modificar(Usuario usuarioActualizado);

    boolean remove(int id, boolean permanentemente);

    // Método fuera del propósito del CRUD
    void enviarCorreoBienvenida(Usuario u);
}

