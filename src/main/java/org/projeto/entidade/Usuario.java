package org.projeto.entidade;


import java.time.Instant;
import java.util.Objects;

public final class Usuario {

    private final String nome;
    private final String email;
    private final Instant logadoEm;
    private boolean online;

    public Usuario(String nome, String email) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome de usuário não pode ser vazio.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser vazio.");
        }

        this.nome = nome.trim();
        this.email = email.trim();
        this.logadoEm = Instant.now();
        this.online = true;
    }

    public Usuario(String nome, String email, Instant logadoEm) {
        this.nome = nome;
        this.email = email;
        this.logadoEm = logadoEm;
        this.online = true;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Instant getLogadoEm() {
        return logadoEm;
    }

    public boolean isOnline() {
        return online;
    }

    public void logout() {
        this.online = false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Usuario)) return false;
        Usuario outro = (Usuario) obj;
        return nome.equalsIgnoreCase(outro.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase());
    }

    @Override
    public String toString() {
        return nome + " <" + email + ">";
    }
}