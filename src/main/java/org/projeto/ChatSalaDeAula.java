package org.projeto;


import org.projeto.entidade.Mensagem;
import org.projeto.entidade.Usuario;
import org.projeto.repositorio.UsuarioRepositorio;
import org.projeto.servico.ChatServico;
import org.projeto.validacao.ValidadorEmail;

import java.util.List;
import java.util.Scanner;

public class ChatSalaDeAula {

    private final UsuarioRepositorio usuarioRepositorio = new UsuarioRepositorio();
    private final ChatServico chatServico = new ChatServico(usuarioRepositorio);
    private final Scanner scanner = new Scanner(System.in);
    private Usuario usuarioLogado = null;

    public static void main(String[] args) {
        ChatSalaDeAula app = new ChatSalaDeAula();
        app.iniciar();
    }

    public void iniciar() {
        imprimirCabecalho();

        while (true) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Login");
            System.out.println("2 - Listar usuários logados");
            System.out.println("3 - Enviar mensagem");
            System.out.println("4 - Ver histórico de mensagens entre dois usuários");
            System.out.println("5 - Logout");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1" -> login();
                case "2" -> listarUsuarios();
                case "3" -> enviarMensagem();
                case "4" -> mostrarHistorico();
                case "5" -> logout();
                case "0" -> {
                    System.out.println("Encerrando Chat Sala De Aula. Até logo.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void imprimirCabecalho() {
        System.out.println("=================================");
        System.out.println("        Chat Sala De Aula      ");
        System.out.println("=================================");
    }

    private void login() {

        if (usuarioLogado != null) {
            System.out.println("Você já está logado.");
            return;
        }

        System.out.print("Nome de usuário: ");
        String nome = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        if (!ValidadorEmail.validar(email)) {
            System.out.println("Email inválido.");
            return;
        }

        Usuario usuario;
        try {
            usuario = new Usuario(nome, email);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        boolean sucesso = usuarioRepositorio.login(usuario);

        if (sucesso) {
            usuarioLogado = usuario;
            System.out.println("Login realizado com sucesso.");
            System.out.println("Usuários logados: " +
                    usuarioRepositorio.quantidadeLogados() + "/10");
        } else {
            System.out.println("Login falhou (usuário já logado ou limite atingido).");
        }
    }


    private void listarUsuarios() {
        List<Usuario> usuarios = usuarioRepositorio.listarUsuariosLogados();

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário logado.");
            return;
        }

        usuarios.forEach(u ->
                System.out.println(" - " + u.getNome() + " (" + u.getEmail() + ")"));
    }

    private void enviarMensagem() {

        if (usuarioLogado == null) {
            System.out.println("Você precisa estar logado para realizar esta ação.");
            return;
        }

        System.out.print("Remetente: ");
        String remetente = scanner.nextLine().trim();

        System.out.print("Destinatário: ");
        String destinatario = scanner.nextLine().trim();

        System.out.print("Mensagem: ");
        String conteudo = scanner.nextLine().trim();

        chatServico.enviarMensagem(remetente, destinatario, conteudo);
    }

    private void mostrarHistorico() {

        System.out.print("Usuário A: ");
        String a = scanner.nextLine().trim();

        System.out.print("Usuário B: ");
        String b = scanner.nextLine().trim();

        List<Mensagem> historico = chatServico.mensagensEntre(a, b);

        if (historico.isEmpty()) {
            System.out.println("Nenhuma mensagem encontrada.");
            return;
        }

        historico.forEach(System.out::println);
    }

    private void logout() {

        System.out.print("Usuário para logout: ");
        String nome = scanner.nextLine().trim();

        boolean ok = usuarioRepositorio.logout(nome);

        System.out.println(ok
                ? "Logout realizado."
                : "Usuário não encontrado.");
    }
}