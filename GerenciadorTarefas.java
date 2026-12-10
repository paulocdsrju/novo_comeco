import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GerenciadorTarefas {
    private static class Tarefa {
        private final String descricao;
        private boolean concluida;

        private Tarefa(String descricao) {
            this.descricao = descricao;
        }
    }

    public static void main(String[] args) {
        List<Tarefa> tarefas = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("NOVO COMEÇO | Gerenciador de tarefas");
            while (true) {
                System.out.println("\n1 - Adicionar | 2 - Listar | 3 - Concluir | 4 - Listar pendentes | 0 - Sair");
                if (!scanner.hasNextLine()) return;
                switch (scanner.nextLine().trim()) {
                    case "1":
                        System.out.print("Descrição: ");
                        if (!scanner.hasNextLine()) return;
                        String descricao = scanner.nextLine().trim();
                        if (descricao.isEmpty()) {
                            System.out.println("A descrição não pode estar vazia.");
                        } else {
                            tarefas.add(new Tarefa(descricao));
                            System.out.println("Tarefa adicionada.");
                        }
                        break;
                    case "2":
                        listar(tarefas, false);
                        break;
                    case "3":
                        System.out.print("Número da tarefa: ");
                        if (!scanner.hasNextLine()) return;
                        try {
                            int numero = Integer.parseInt(scanner.nextLine().trim());
                            if (numero < 1 || numero > tarefas.size()) {
                                System.out.println("Tarefa inexistente.");
                            } else {
                                Tarefa tarefa = tarefas.get(numero - 1);
                                if (tarefa.concluida) {
                                    System.out.println("Essa tarefa já foi concluída.");
                                } else {
                                    tarefa.concluida = true;
                                    System.out.println("Tarefa concluída.");
                                }
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Informe um número inteiro válido.");
                        }
                        break;
                    case "4":
                        listar(tarefas, true);
                        break;
                    case "0":
                        System.out.println("Até logo!");
                        return;
                    default:
                        System.out.println("Opção inválida.");
                }
            }
        }
    }

    private static void listar(List<Tarefa> tarefas, boolean apenasPendentes) {
        boolean exibiu = false;
        for (int i = 0; i < tarefas.size(); i++) {
            Tarefa tarefa = tarefas.get(i);
            if (apenasPendentes && tarefa.concluida) continue;
            System.out.printf("%d. [%s] %s%n", i + 1, tarefa.concluida ? "x" : " ", tarefa.descricao);
            exibiu = true;
        }
        if (!exibiu) {
            System.out.println(apenasPendentes ? "Nenhuma tarefa pendente." : "Nenhuma tarefa cadastrada.");
        }
    }
}
