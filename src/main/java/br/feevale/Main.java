package br.feevale;

import br.feevale.puzzle.respostas.RespostaDetalhada;
import br.feevale.puzzle.algoritmos.BuscaEmLargura;
import br.feevale.puzzle.algoritmos.BuscaPelaMelhorEscolha;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static br.feevale.puzzle.respostas.RespostaUtil.*;

/**
 * Classe principal responsável por executar diferentes algoritmos de busca
 * em uma lista de entradas de estados do quebra-cabeça 8-puzzle.
 * 
 * <p>Os algoritmos utilizados são:</p>
 * <ul>
 *     <li>{@link BuscaEmLargura} – busca exaustiva em largura</li>
 *     <li>{@link BuscaPelaMelhorEscolha} – busca com heurística</li>
 * </ul>
 * A saída inclui o estado analisado, o horário da execução e os resultados
 * de cada busca, incluindo caminho (opcional), custo e tempo de execução.
 * 
 * <p>Ao final de todas as execuções, é mostrada uma tabela com todos os dados coletados</p>
 */
public class Main {

    /**
     * Define se o caminho da solução deve ser impresso junto com o resultado.
     */
    private static final boolean MOSTRAR_CAMINHO = true;
    private static final List<RespostaDetalhada> RESPOSTAS = new ArrayList<>();

    /**
     * Ponto de entrada da aplicação. Executa os algoritmos de busca para uma
     * lista predefinida de estados do puzzle.
     *
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        final String[] entradas = {
                "1230451a", // Erro
                "123405678", // Pronto
                "123045678", // Muito Rápido
                "462137085", // Rápido
                "658024317", // Médio
                "276314850", // Lento
                "876543210", // Lento
                "876504321", // Lento
        };

        for (final var entrada : entradas) {
            System.out.println("\nEntrada: " + entrada + " | Horário: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
            executarBuscaEmLargura(entrada);
            executarBuscaPelaMelhorEscolha(entrada);
        }

        imprimirTabelaResultados(RESPOSTAS);
    }

    /**
     * Executa o algoritmo de busca em largura para o estado inicial informado
     * e imprime a resposta formatada.
     *
     * @param estadoInicial O estado inicial do puzzle
     */
    private static void executarBuscaEmLargura(final String estadoInicial) {
        final var resposta = BuscaEmLargura.executar(estadoInicial);
        RESPOSTAS.add(new RespostaDetalhada(estadoInicial, BuscaEmLargura.class.getSimpleName(), resposta));
        resposta.imprimir(MOSTRAR_CAMINHO);
    }

    /**
     * Executa o algoritmo de busca pela melhor escolha para o estado inicial informado
     * e imprime a resposta formatada.
     *
     * @param estadoInicial O estado inicial do puzzle
     */
    private static void executarBuscaPelaMelhorEscolha(final String estadoInicial) {
        final var resposta = BuscaPelaMelhorEscolha.executar(estadoInicial);
        RESPOSTAS.add(new RespostaDetalhada(estadoInicial, BuscaPelaMelhorEscolha.class.getSimpleName(), resposta));
        resposta.imprimir(MOSTRAR_CAMINHO);
    }

}
