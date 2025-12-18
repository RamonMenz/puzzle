package br.feevale.puzzle.respostas;

/**
 * Wrapper de apoio para associar uma {@link Resposta} a informações adicionais como:
 * a entrada original do puzzle e o nome do algoritmo utilizado.
 *
 * <p>Essa classe é utilizada para facilitar a exibição de dados tabulares em análises comparativas
 * de desempenho entre diferentes estratégias de resolução.</p>
 */
public record RespostaDetalhada(

        String entrada,
        String algoritmo,
        Resposta resposta

) {

}
