import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class TesteGerenciadorTarefas {
    public static void main(String[] args) {
        verificar("2\n0\n", "Nenhuma tarefa cadastrada.", "Até logo!");
        verificar("1\n  \n2\n0\n", "A descrição não pode estar vazia.",
                "Nenhuma tarefa cadastrada.");
        verificar("1\nEstudar Java\n2\n3\n1\n2\n0\n",
                "[ ] Estudar Java", "Tarefa concluída.", "[x] Estudar Java");
        verificar("3\n99\n3\nabc\n8\n0\n", "Tarefa inexistente.",
                "Informe um número inteiro válido.", "Opção inválida.");
        verificar("4\n0\n", "Nenhuma tarefa pendente.");
        String pendentes = verificar("1\nComprar pão\n1\nPagar conta\n1\nEstudar Java\n3\n2\n4\n0\n",
                "Tarefa concluída.", "1. [ ] Comprar pão", "3. [ ] Estudar Java");
        if (pendentes.contains("2. [")) {
            throw new AssertionError("O filtro exibiu uma tarefa concluída ou renumerou a lista.");
        }
        verificar("1\nPagar conta\n3\n1\n3\n1\n4\n0\n",
                "Tarefa concluída.", "Essa tarefa já foi concluída.", "Nenhuma tarefa pendente.");
        String incompleta = verificar("1\nEstudar Java\n3\n", "Tarefa adicionada.", "Número da tarefa:");
        if (incompleta.contains("Tarefa concluída.")) {
            throw new AssertionError("Uma conclusão sem número não deveria ser aceita.");
        }
        verificar("1\nEstudar Java\n3\n0\n3\n2\n4\n3\n1\n4\n0\n",
                "Tarefa inexistente.", "Tarefa inexistente.", "1. [ ] Estudar Java",
                "Tarefa concluída.", "Nenhuma tarefa pendente.");
        verificar(" 1 \n  Gerar relatório  mensal  \n 3 \n 1 \n 2 \n 0 \n",
                "Tarefa adicionada.", "Tarefa concluída.", "1. [x] Gerar relatório  mensal", "Até logo!");
        System.out.println("10 fluxos de console aprovados.");
    }

    private static String verificar(String entrada, String... esperados) {
        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captura);
            GerenciadorTarefas.main(new String[0]);
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
        String resultado = buffer.toString(StandardCharsets.UTF_8);
        int posicao = 0;
        for (String esperado : esperados) {
            int encontrado = resultado.indexOf(esperado, posicao);
            if (encontrado < 0) {
                throw new AssertionError("Saída esperada não encontrada: " + esperado);
            }
            posicao = encontrado + esperado.length();
        }
        return resultado;
    }
}
