package br.feevale.puzzle.algoritmos;

import br.feevale.puzzle.EstadoPuzzle;
import br.feevale.puzzle.respostas.Resposta;

import java.time.Duration;
import java.time.Instant;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

import static br.feevale.puzzle.enums.MensagemErro.NAO_SOLUCIONADO;
import static br.feevale.puzzle.enums.MensagemLog.BUSCA_EM_LARGURA_INICIADA;
import static br.feevale.puzzle.enums.Resultado.*;

/**
 * Classe responsável por executar o algoritmo de busca em largura
 * para resolver o puzzle a partir de um estado inicial.
 *
 * <p>Essa implementação percorre todos os estados possíveis do puzzle até encontrar a solução
 * ou esgotar todas as possibilidades, utilizando uma fila e um conjunto de estados já visitados.</p>
 */
public class BuscaEmLargura {

    /**
     * Executa o algoritmo de busca em largura para tentar resolver o puzzle.
     *
     * @param estadoInicial Uma {@code String} que representa o estado inicial do puzzle
     * @return Um objeto {@link Resposta} contendo o resultado da execução
     */
    public static Resposta executar(final String estadoInicial) {
        Instant start = Instant.now();
        int contadorFilhos = 0;

        final Queue<EstadoPuzzle> abertos = new LinkedList<>();
        final Set<EstadoPuzzle> fechados = new HashSet<>();

        try {
            final EstadoPuzzle inicial = new EstadoPuzzle(estadoInicial);
            abertos.add(inicial);
        } catch (IllegalArgumentException e) {
            return new Resposta(FALHA, null, Duration.between(start, Instant.now()).toMillis(), null, null, e.getMessage());
        }

        BUSCA_EM_LARGURA_INICIADA.log();

        while (!abertos.isEmpty()) {
            final EstadoPuzzle atual = abertos.poll();

            if (atual.igualAoObjetivo())
                return new Resposta(SUCESSO, atual, Duration.between(start, Instant.now()).toMillis(), atual.getCusto(), contadorFilhos, null);

            for (final var filho : atual.gerarFilhos()) {
                contadorFilhos++;
                if (abertos.contains(filho) || fechados.contains(filho)) continue;
                abertos.add(filho);
            }
            
            fechados.add(atual);
        }

        return new Resposta(FALHA, null, Duration.between(start, Instant.now()).toMillis(), null, null, NAO_SOLUCIONADO.texto());
    }

}
