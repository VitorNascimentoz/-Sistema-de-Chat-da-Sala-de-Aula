package org.projeto.entidade;

import java.time.Instant;

public final class Mensagem {

    private final String remetente;
    private final String destinatario;
    private final String conteudo;
    private final Instant dataHora;

    public Mensagem(String remetente, String destinatario, String conteudo) {
        if (remetente == null || destinatario == null || conteudo == null) {
            throw new IllegalArgumentException("Remetente, destinatário e conteúdo são obrigatórios.");
        }

        this.remetente = remetente;
        this.destinatario = destinatario;
        this.conteudo = conteudo.trim();
        this.dataHora = Instant.now();
    }

    public Mensagem(String remetente, String destinatario, String conteudo, Instant dataHora) {
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.conteudo = conteudo;
        this.dataHora = dataHora;
    }

    public String getRemetente() {
        return remetente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getConteudo() {
        return conteudo;
    }

    public Instant getDataHora() {
        return dataHora;
    }

    @Override
    public String toString() {
        return "[" + dataHora + "] " + remetente + " -> " + destinatario + ": " + conteudo;
    }
}
