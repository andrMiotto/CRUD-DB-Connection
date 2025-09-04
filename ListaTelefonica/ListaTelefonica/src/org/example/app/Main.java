package org.example.app;


import org.example.dao.ContatoDao;
import org.example.model.Contato;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();


    }

    public static void inicio() {
        boolean sair = false;

        System.out.println("=== LISTA TELEFONICA ===");
        System.out.println("1 - Cadastrar contato");
        System.out.println("2 - Listar todos os contatos");
        System.out.println("3 - Buscar contato por nome");
        System.out.println("4 - Atualizar dados do contato");
        System.out.println("5 - Remover contato");

        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");

        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao) {
            case 1: {
                cadastrarContato();
                break;
            }

            case 2: {

                listarContatos();
                break;
            }
            case 3: {
                buscarContatoPorNome();
                break;
            }
            case 4: {
                atualizarContato();
                break;
            }

            case 6: {
                sair = true;
                break;
            }
        }

        if (!sair) {
            inicio();
        }


    }

    public static void cadastrarContato() {
        System.out.println("-- CADASTRAR CONTATO --");
        inserirDados(1, 0);
    }


    public static void listarContatos() {
        System.out.println("=== Listar Contatos ===");
        var dao = new ContatoDao();

        try {
            List<Contato> contatos = dao.listarContatos();
            for (Contato contato : contatos) {
                System.out.println("===========");
                System.out.println("ID: " + contato.getId());
                System.out.println("NOME: " + contato.getNome());
                System.out.println("TELEFONE: " + contato.getTelefone());
                System.out.println("EMAIL: " + contato.getEmail());
                System.out.println("OBSERVACAO: " + contato.getObservacao());

            }
        } catch (SQLException e) {
            System.out.println("Erro de conexao no banco");
            e.printStackTrace();

        }


    }

    public static void buscarContatoPorNome() {
        System.out.println("=== BUSCAR POR NOME ===");
        System.out.println("Digite o nome do contato que deseja buscar");
        String nome = SC.nextLine();

        var dao = new ContatoDao();
        try {
            List<Contato> contatos = dao.buscarContatoPorNome(nome);
            List<Integer> idContatos = exibirContatos(contatos);


        } catch (SQLException e) {
            System.out.println("Erro de conexao no banco");
            e.printStackTrace();
        }

    }

    public static List<Integer> exibirContatos(List<Contato> contatos) {
        List<Integer> idContatos = new ArrayList<>();
        for (Contato contato : contatos) {
            System.out.println("===========");
            System.out.println("ID: " + contato.getId());
            System.out.println("NOME: " + contato.getNome());
            System.out.println("TELEFONE: " + contato.getTelefone());
            System.out.println("EMAIL: " + contato.getEmail());
            System.out.println("OBSERVACAO: " + contato.getObservacao());

            idContatos.add(contato.getId());

        }
        return idContatos;
    }


    public static void inserirDados(int opcao, int id) {
        var dao = new ContatoDao();
        System.out.println("Nome do contato:");
        String nome = SC.nextLine();

        System.out.println("Telefone do contato:");
        String telefone = SC.nextLine();

        System.out.println("Email do contato:");
        String email = SC.nextLine();

        System.out.println("Observação:");
        String observacao = SC.nextLine();

        switch (opcao) {
            case 1 -> {
                try {
                    var contato = new Contato(nome, telefone, email, observacao);
                    dao.inserirContato(contato);
                    System.out.println("Contato inserido com sucesso!");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            case 2 -> {
                try {
                    var contato = new Contato(id, nome, telefone, email, observacao);
                    dao.atualizarContato(contato);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    public static void atualizarContato() {
        System.out.println("-- ATUALIZAR CONTATO --");
        List<Integer> idContatos = new ArrayList<>();
        List<Contato> contatos = new ArrayList<>();
        var dao = new ContatoDao();
        try {
            contatos = dao.listarContatos();
            idContatos = exibirContatos(contatos);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("ID do contato para edição:");
        int id = SC.nextInt();
        SC.nextLine();

        if (idContatos.contains(id)) {
            inserirDados(2, id);
        } else {
            System.out.println("Opção inválida!");
            atualizarContato();
        }
    }

}