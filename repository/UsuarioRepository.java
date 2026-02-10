package repository;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class  UsuarioRepository{
    private List<Usuario> usuarios = new ArrayList<>();

    //SALVAR
    public void salvar(Usuario usuario){
        usuarios.add(usuario);
    }

    //LISTAR
    public List<Usuario> listar(){
        return usuarios;
    }

    //BUSCAR POR ID
    public Usuario buscarPorId(long id){
        for (Usuario u: usuarios) {
            if (u.getId()==id){
                return u;
            }
        }
        return null;
    }

    //ATUALIZAR
    public void atualizar(Usuario usuario) {
        for (Usuario u : usuarios) {
            if (u.getId() == usuario.getId()) {
                u.setNome(usuario.getNome());
                u.setEmail(usuario.getEmail());
            }
        }
    }

//REMOVER
    public void remover(long id) {
        usuarios.removeIf(u -> u.getId() == id);
    }
}