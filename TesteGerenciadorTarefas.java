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
        System.out.println("4 fluxos de console aprovados.");
    }

    private static void verificar(String entrada, String... esperados) {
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
    }
}
