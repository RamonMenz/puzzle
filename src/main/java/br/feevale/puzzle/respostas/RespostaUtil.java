package br.feevale.puzzle.respostas;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe utilitária responsável por imprimir uma tabela formatada no console
 * com os resultados de execuções de algoritmos de resolução de problemas.
 *
 * <p>Esta classe não pode ser instanciada.</p>
 */
public final class RespostaUtil {

    /**
     * Construtor privado para impedir a instanciação da classe utilitária.
     *
     * @throws IllegalStateException sempre que for chamado.
     */
    private RespostaUtil() {
        throw new IllegalStateException("Classe utilitária não pode ser instanciada.");
    }

    /**
     * Imprime uma tabela formatada no console com os resultados das execuções de algoritmos de resolução de problemas.
     *
     * <p>A tabela inclui informações como a string de entrada do problema, o nome do algoritmo,
     * o resultado da execução, a duração (em milissegundos), o custo da solução, a quantidade de
     * estados gerados e a mensagem de erro (caso exista).</p>
     *
     * @param respostas uma lista de {@link RespostaDetalhada},
     * onde cada item contém a entrada, o nome do algoritmoe a {@link Resposta} com os dados da execução.
     */
    public static void imprimirTabelaResultados(List<RespostaDetalhada> respostas) {
        System.out.println();
        if (respostas == null || respostas.isEmpty()) {
            System.out.println("Nenhum resultado para exibir.");
            return;
        }

        final String[] cabecalhos = {
                "Entrada", "Algoritmo", "Resultado", "Duração (ms)", "Custo", "Estados Gerados", "Erro"
        };

        List<String[]> linhas = respostas.stream().map(rd -> {
            Resposta r = rd.resposta();
            return new String[]{
                    rd.entrada(),
                    rd.algoritmo(),
                    r.resultado().name(),
                    r.duracao() != null ? r.duracao().toString() : "-",
                    r.custo() != null ? r.custo().toString() : "-",
                    r.estadosGerados() != null ? r.estadosGerados().toString() : "-",
                    r.mensagemErro() != null ? r.mensagemErro() : "-"
            };
        }).toList();

        int[] larguras = calcularLarguras(cabecalhos, linhas);
        String formato = construirFormato(larguras);

        imprimirLinhaSeparadora(larguras);
        System.out.printf(formato, (Object[]) cabecalhos);
        imprimirLinhaSeparadora(larguras);
        for (String[] linha : linhas) {
            System.out.printf(formato, (Object[]) linha);
        }
        imprimirLinhaSeparadora(larguras);
    }

    /**
     * Calcula a largura ideal de cada coluna da tabela, com base nos cabeçalhos e nas linhas de dados.
     *
     * @param cabecalhos os títulos das colunas.
     * @param linhas     os dados a serem exibidos.
     * @return um array com a largura máxima de cada coluna.
     */
    private static int[] calcularLarguras(String[] cabecalhos, List<String[]> linhas) {
        int[] larguras = new int[cabecalhos.length];
        for (int i = 0; i < cabecalhos.length; i++) {
            larguras[i] = cabecalhos[i].length();
        }
        for (String[] linha : linhas) {
            for (int i = 0; i < linha.length; i++) {
                larguras[i] = Math.max(larguras[i], linha[i].length());
            }
        }
        return larguras;
    }

    /**
     * Constrói uma string de formato (`printf`) para alinhar as colunas da tabela com base nas larguras.
     *
     * @param larguras as larguras de cada coluna.
     * @return a string de formato para `printf`.
     */
    private static String construirFormato(int[] larguras) {
        return Arrays.stream(larguras)
                .mapToObj(l -> "%-" + l + "s | ")
                .collect(Collectors.joining("", "| ", "%n"));
    }

    /**
     * Imprime uma linha separadora (horizontal) com base nas larguras das colunas.
     *
     * @param larguras as larguras de cada coluna.
     */
    private static void imprimirLinhaSeparadora(int[] larguras) {
        StringBuilder sb = new StringBuilder();
        sb.append("+-");
        for (int largura : larguras) {
            sb.append("-".repeat(largura)).append("-+-");
        }
        System.out.println(sb.substring(0, sb.length() - 1));
    }
}
