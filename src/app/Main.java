package app;

import controller.TaskManager;
import model.Tarefa;
import model.TarefaPrioritaria;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = 0;

            do {
                exibirMenu();
                try {
                    opcao = scanner.nextInt();
                    scanner.nextLine(); 

                    switch (opcao) {
                        case 1 ->
                            criarTarefa(manager, scanner);
                        case 2 ->
                            manager.listarTarefas();
                        case 3 ->
                            concluirTarefa(manager, scanner);
                        case 4 ->
                            removerTarefa(manager, scanner);
                        case 5 ->
                            System.out.println("Encerrando o sistema. Até mais!");
                        default ->
                            System.out.println("Opção inválida! Tente novamente.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Por favor, insira um número válido.");
                    scanner.nextLine(); 
                    opcao = 0;
                }
            } while (opcao != 5);
        }
    }

    private static void exibirMenu() {
        System.out.println("\n===== GERENCIADOR DE TAREFAS =====");
        System.out.println("1. Criar nova tarefa");
        System.out.println("2. Listar tarefas");
        System.out.println("3. Marcar tarefa como concluída");
        System.out.println("4. Remover tarefa");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void criarTarefa(TaskManager manager, Scanner scanner) {
        System.out.print("Digite o título da tarefa: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite a descrição da tarefa: ");
        String descricao = scanner.nextLine();

        System.out.print("A tarefa possui prioridade? (S/N): ");
        String ehPrioritaria = scanner.nextLine();

        if (ehPrioritaria.equalsIgnoreCase("S")) {
            System.out.print("Digite a prioridade: ");
            String prioridade = scanner.nextLine();
            manager.adicionarTarefa(new TarefaPrioritaria(titulo, descricao, prioridade));
        } else {
            manager.adicionarTarefa(new Tarefa(titulo, descricao));
        }
    }

    private static void concluirTarefa(TaskManager manager, Scanner scanner) {
        System.out.print("Digite o ID da tarefa que deseja concluir: ");
        int id = scanner.nextInt();
        if (manager.concluirTarefa(id)) {
            System.out.println("Tarefa marcada como concluída!");
        } else {
            System.out.println("Tarefa com ID " + id + " não encontrada.");
        }
    }

    private static void removerTarefa(TaskManager manager, Scanner scanner) {
        System.out.print("Digite o ID da tarefa que deseja remover: ");
        int id = scanner.nextInt();
        if (manager.removerTarefa(id)) {
            System.out.println("Tarefa removida com sucesso!");
        } else {
            System.out.println("Tarefa com ID " + id + " não encontrada.");
        }
    }
}
