// Integrantes:
// Jacielton Jhone Gregorio da Silva
// Eryclison Davidson Pereira da Silva
// Isaac Grabriel de Almeida Gomes
// Christyan Fernando Milanez Lima
// Andre Cleber Pena Silva

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class AgendaApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static final AgendaManager manager = new AgendaManager();

    public static void main(String[] args) {
        boolean rodando = true;

        while (rodando) {
            mostrarMenu();
            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    opcaoAdicionar();
                    break;

                case "2":
                    opcaoBuscar();
                    break;

                case "3":
                    opcaoRemover();
                    break;

                case "4":
                    opcaoListarTodos();
                    break;

                case "5":
                    opcaoSalvarCSV();
                    break;

                case "6":
                    opcaoCarregarCSV();
                    break;

                case "7":
                    System.out.println("Saindo... Até mais.");
                    rodando = false;
                    break;

                default:
                    System.out.println("Opção inválida. Digite um número de 1 a 7.");
            }

            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("=== AGENDA ELETRÔNICA ===");
        System.out.println("1. Adicionar Contato");
        System.out.println("2. Buscar Contato");
        System.out.println("3. Remover Contato");
        System.out.println("4. Listar Todos os Contatos");
        System.out.println("5. Salvar em CSV");
        System.out.println("6. Carregar de CSV");
        System.out.println("7. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void opcaoAdicionar() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        try {
            Contato c = new Contato(nome, telefone, email);
            manager.adicionarContato(c);
            System.out.println("Contato adicionado com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void opcaoBuscar() {
        System.out.print("Nome do contato a buscar: ");
        String nome = scanner.nextLine().trim();
        try {
            Contato c = manager.buscarContato(nome);
            System.out.println("Contato encontrado:");
            System.out.println(c);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void opcaoRemover() {
        System.out.print("Nome do contato a remover: ");
        String nome = scanner.nextLine().trim();
        try {
            manager.removerContato(nome);
            System.out.println("Contato removido com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void opcaoListarTodos() {
        System.out.println("1) Listar todos (ordem de inserção)");
        System.out.println("2) Listar ordenados por nome");
        System.out.println("3) Buscar por domínio de email");
        System.out.print("Escolha: ");

        String sub = scanner.nextLine().trim();

        switch (sub) {
            case "1":
                List<Contato> todos = manager.listarTodosContatos();
                if (todos.isEmpty()) {
                    System.out.println("Agenda vazia.");
                } else {
                    System.out.println("Contatos:");
                    for (Contato c : todos) {
                        System.out.println(c);
                    }
                }
                break;

            case "2":
                List<Contato> ordenados = manager.listarContatosOrdenados();
                if (ordenados.isEmpty()) {
                    System.out.println("Agenda vazia.");
                } else {
                    System.out.println("Contatos ordenados:");
                    for (Contato c : ordenados) {
                        System.out.println(c);
                    }
                }
                break;

            case "3":
                System.out.print("Digite o domínio (ex: gmail.com): ");
                String dominio = scanner.nextLine().trim();
                List<Contato> encontrados = manager.buscarPorDominioEmail(dominio);

                if (encontrados.isEmpty()) {
                    System.out.println("Nenhum contato encontrado para o domínio: " + dominio);
                } else {
                    System.out.println("Contatos encontrados:");
                    for (Contato c : encontrados) {
                        System.out.println(c);
                    }
                }
                break;

            default:
                System.out.println("Opção inválida.");
        }
    }

    private static void opcaoSalvarCSV() {
        System.out.print("Nome do arquivo para salvar (ex: contatos.csv): ");
        String arquivo = scanner.nextLine().trim();

        try {
            manager.salvarContatosCSV(arquivo);
            System.out.println("Agenda salva em: " + arquivo);
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    private static void opcaoCarregarCSV() {
        System.out.print("Nome do arquivo para carregar (ex: contatos.csv): ");
        String arquivo = scanner.nextLine().trim();

        try {
            manager.carregarContatosCSV(arquivo);
            System.out.println("Agenda carregada a partir de: " + arquivo);
        } catch (IOException e) {
            System.out.println("Erro ao carregar arquivo: " + e.getMessage());
        }
    }
}
