package entity.usuarios;

import entity.usuarios.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private List<Usuario> usuarios = new ArrayList<>();

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarios;
    }
}