package br.feevale.puzzle.respostas;

import static br.feevale.puzzle.enums.MensagemLog.CAMINHO;

import br.feevale.puzzle.EstadoPuzzle;
import br.feevale.puzzle.enums.Resultado;

/**
 * Representa a resposta de uma tentativa de resolução do puzzle.
 *
 * <p>Esta classe encapsula o resultado obtido, o estado final do puzzle (caso resolvido),
 * a duração da execução, o custo da solução (profundidade do caminho),
 * e uma mensagem de erro (caso aplicável).</p>
 *
 * @param resultado Resultado da tentativa (ex: SUCESSO, FALHA, etc.)
 * @param puzzleResolvido Estado final do puzzle se a resolução foi bem-sucedida, ou {@code null} caso contrário
 * @param duracao Duração da tentativa em milissegundos
 * @param custo Custo da solução (nível ou profundidade), ou {@code null} se não aplicável
 * @param estadosGerados Quantidade total de estados gerados durante a busca, ou {@code null} se não aplicável
 * @param mensagemErro Mensagem de erro explicando a falha, ou {@code null} se não houve erro
 */
public record Resposta (

    Resultado resultado,
    EstadoPuzzle puzzleResolvido,
    Long duracao,
    Integer custo,
    Integer estadosGerados,
    String mensagemErro

) {

    private static final String SEPARADOR = "------------------------------";
    private static final boolean IMPRIMIR_COMO_LINHA = true;

    /**
     * Imprime os dados da resposta no console.
     *
     * @param mostrarCaminho se {@code true}, imprime também o caminho até o estado resolvido, se houver
     */
    public void imprimir(final boolean mostrarCaminho) {
        System.out.println(SEPARADOR);

        System.out.println("Resultado: " + resultado);
        if (mensagemErro != null) {
            System.out.println("Erro: " + mensagemErro);
        }

        System.out.println("Duração: " + duracao + " milissegundos");
        if (custo != null) System.out.println("Custo: " + custo + " níveis");
        if (estadosGerados != null) System.out.println("Estados gerados: " + estadosGerados);

        if (puzzleResolvido != null && mostrarCaminho) {
            CAMINHO.log();
            puzzleResolvido.imprimirCaminho(IMPRIMIR_COMO_LINHA);
        }

        System.out.println(SEPARADOR);
    }

}
