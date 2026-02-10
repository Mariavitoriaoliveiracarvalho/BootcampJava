package service;

import model.Usuario;
import repository.UsuarioRepository;

import java.util.List;

public class UsuarioService{
    private UsuarioRepository repository = new UsuarioRepository();

    //CRIAR USUARIO
    public void criarUsuario(String nome, String email) {
        Usuario usuario = new Usuario(nome, email);
        repository.salvar(usuario);
    }

    //LISTAR USUARIO
    public List<Usuario> listarUsuarios() {
        return repository.listar();
    }

    //BUSCAR POR ID
    public Usuario buscarUsuarioPorId(long id) {
        return repository.buscarPorId(id);
    }

    //ATUALIZAR USUARIO
    public boolean atualizarUsuario(long id, String nome, String email) {
        Usuario existente = repository.buscarPorId(id);
        if (existente != null) {
            Usuario usuario = new Usuario(nome, email);
            repository.atualizar(existente);
            return true;
        }
        return false;
    }

    //REMOVER USUARIO
    public boolean removerUsuario(long id) {
        Usuario existente = repository.buscarPorId(id);
        if(existente != null) {
            repository.remover(id);
            return true;
        }
        return false;
    }
}