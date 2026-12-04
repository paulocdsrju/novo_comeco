import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GerenciadorTarefas {
    public static void main(String[] args) {
        List<String> tarefas = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("NOVO COMEÇO | Gerenciador de tarefas");
            while (true) {
                System.out.println("\n1 - Adicionar | 2 - Listar | 0 - Sair");
                if (!scanner.hasNextLine()) return;
                switch (scanner.nextLine().trim()) {
                    case "1":
                        System.out.print("Descrição: ");
                        if (!scanner.hasNextLine()) return;
                        String descricao = scanner.nextLine().trim();
                        if (descricao.isEmpty()) {
                            System.out.println("A descrição não pode estar vazia.");
                        } else {
                            tarefas.add(descricao);
                            System.out.println("Tarefa adicionada.");
                        }
                        break;
                    case "2":
                        if (tarefas.isEmpty()) System.out.println("Nenhuma tarefa cadastrada.");
                        for (int i = 0; i < tarefas.size(); i++) {
                            System.out.printf("%d. %s%n", i + 1, tarefas.get(i));
                        }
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
}
