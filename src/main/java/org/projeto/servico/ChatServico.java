package org.projeto.servico;


import org.projeto.entidade.Mensagem;
import org.projeto.entidade.Usuario;
import org.projeto.repositorio.UsuarioRepositorio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ChatServico {

    private final UsuarioRepositorio usuarioRepositorio;
    private final List<Mensagem> mensagens = new ArrayList<>();

    public ChatServico(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    public boolean enviarMensagem(String remetenteNome, String destinatarioNome, String conteudo) {

        if (remetenteNome.equalsIgnoreCase(destinatarioNome)) {
            System.out.println("Você não pode enviar mensagem para si mesmo.");
            return false;
        }

        Optional<Usuario> remetente = usuarioRepositorio.buscarPorNome(remetenteNome);
        Optional<Usuario> destinatario = usuarioRepositorio.buscarPorNome(destinatarioNome);

        if (remetente.isEmpty()) {
            System.out.println("Remetente não está logado.");
            return false;

        }else if (destinatario.isEmpty()) {
            System.out.println("Destinatário não encontrado ou offline.");
            return false;
        }

        Mensagem mensagem = new Mensagem(remetenteNome, destinatarioNome, conteudo);
        mensagens.add(mensagem);

        System.out.println("Mensagem enviada com sucesso.");
        return true;
    }

    public List<Mensagem> mensagensEntre(String usuarioA, String usuarioB) {
        List<Mensagem> resultado = new ArrayList<>();

        for (Mensagem m : mensagens) {
            boolean entreUsuarios =
                    (m.getRemetente().equalsIgnoreCase(usuarioA)
                            && m.getDestinatario().equalsIgnoreCase(usuarioB))
                            || (m.getRemetente().equalsIgnoreCase(usuarioB)
                            && m.getDestinatario().equalsIgnoreCase(usuarioA));

            if (entreUsuarios) {
                resultado.add(m);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public synchronized List<Mensagem> listarTodasMensagens() {
        return Collections.unmodifiableList(new ArrayList<>(mensagens));
    }
}
