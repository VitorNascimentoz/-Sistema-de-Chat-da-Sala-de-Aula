package org.projeto.repositorio;



import org.projeto.entidade.Usuario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class UsuarioRepositorio {

    private static final int MAX_USUARIOS_LOGADOS = 10;
    private final List<Usuario> usuariosLogados = new ArrayList<>();

    public boolean login(Usuario novoUsuario) {
        if (usuariosLogados.size() >= MAX_USUARIOS_LOGADOS) {
            return false;
        }

        if (buscarPorNome(novoUsuario.getNome()).isPresent()) {
            // Usuário já está logado
            return false;
        }

        usuariosLogados.add(novoUsuario);
        return true;
    }

    public boolean logout(String nomeUsuario) {
        Optional<Usuario> encontrado = buscarPorNome(nomeUsuario);

        if (encontrado.isEmpty()) {
            return false;
        }

        Usuario usuario = encontrado.get();
        usuario.logout();
        return usuariosLogados.remove(usuario);
    }

    public Optional<Usuario> buscarPorNome(String nome) {
        return usuariosLogados.stream()
                .filter(u -> u.getNome().equalsIgnoreCase(nome) && u.isOnline())
                .findFirst();
    }

    public List<Usuario> listarUsuariosLogados() {
        return Collections.unmodifiableList(new ArrayList<>(usuariosLogados));
    }

    public int quantidadeLogados() {
        return usuariosLogados.size();
    }
}