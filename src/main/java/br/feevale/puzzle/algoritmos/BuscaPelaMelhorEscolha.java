package br.feevale.puzzle.algoritmos;

import br.feevale.puzzle.EstadoPuzzle;
import br.feevale.puzzle.respostas.Resposta;

import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;

import static br.feevale.puzzle.enums.MensagemErro.NAO_SOLUCIONADO;
import static br.feevale.puzzle.enums.MensagemLog.BUSCA_PELA_MELHOR_ESCOLHA_INICIADA;
import static br.feevale.puzzle.enums.Resultado.*;

/**
 * Classe responsável por executar o algoritmo de Busca pela Melhor Escolha,
 * utilizando uma fila de prioridade com heurística baseada na distância de Manhattan.
 * 
 * <p>Essa abordagem é similar ao algoritmo A*, combinando o custo do caminho até o estado atual
 * com uma estimativa da distância até o objetivo.</p>
 */
public class BuscaPelaMelhorEscolha {

    /**
     * Executa a busca pela melhor escolha com base em heurística para tentar resolver o puzzle.
     *
     * @param estadoInicial Uma {@code String} que representa o estado inicial do puzzle
     * @return Um objeto {@link Resposta} contendo o resultado da execução
     */
    public static Resposta executar(final String estadoInicial) {
        Instant start = Instant.now();
        int contadorFilhos = 0;

        final Comparator<EstadoPuzzle> comparador = Comparator
                .comparingInt(ep -> ep.getCusto() + calcularHeuristica(ep));
        final PriorityQueue<EstadoPuzzle> abertos = new PriorityQueue<>(comparador);
        final Set<EstadoPuzzle> fechados = new HashSet<>();

        try {
            final EstadoPuzzle inicial = new EstadoPuzzle(estadoInicial);
            abertos.add(inicial);
        } catch (IllegalArgumentException e) {
            return new Resposta(FALHA, null, Duration.between(start, Instant.now()).toMillis(), null, null, e.getMessage());
        }

        BUSCA_PELA_MELHOR_ESCOLHA_INICIADA.log();

        while (!abertos.isEmpty()) {
            final EstadoPuzzle atual = abertos.poll();

            if (atual.igualAoObjetivo())
                return new Resposta(SUCESSO, atual, Duration.between(start, Instant.now()).toMillis(), atual.getCusto(), contadorFilhos, null);

            for (final var filho : atual.gerarFilhos()) {
                contadorFilhos++;

                final Optional<EstadoPuzzle> optAbertos = abertos.stream()
                        .filter(e -> e.equals(filho))
                        .findFirst();

                if (optAbertos.isPresent() && filho.getCusto() < optAbertos.get().getCusto()) {
                    abertos.remove(optAbertos.get());
                    abertos.add(filho);
                    continue;
                }

                Optional<EstadoPuzzle> optFechados = fechados.stream()
                        .filter(e -> e.equals(filho))
                        .findFirst();

                if (optFechados.isPresent() && filho.getCusto() < optFechados.get().getCusto()) {
                    fechados.remove(optFechados.get());
                    abertos.add(filho);
                    continue;
                }

                abertos.add(filho);
            }

            fechados.add(atual);
        }

        return new Resposta(FALHA, null, Duration.between(start, Instant.now()).toMillis(), null, null, NAO_SOLUCIONADO.texto());
    }
    
    /**
     * Calcula a heurística de distância de Manhattan para um determinado estado do puzzle.
     * Essa heurística estima o custo restante até o objetivo.
     *
     * @param estado O estado atual do puzzle.
     * @return A soma das distâncias de Manhattan de cada peça à sua posição correta.
     */
    private static int calcularHeuristica(final EstadoPuzzle estado) {
        final int[] objetivo = EstadoPuzzle.getObjetivo();
        final int[] quadro = estado.getQuadro();
        
        int h = 0;
        for (int i = 0; i < quadro.length; i++) {
            int valor = quadro[i];
            if (valor != 0) {
                int posAtualX = i % 3;
                int posAtualY = i / 3;
                int posObjetivoIndex = findIndex(objetivo, valor);
                int posObjX = posObjetivoIndex % 3;
                int posObjY = posObjetivoIndex / 3;
                h += Math.abs(posAtualX - posObjX) + Math.abs(posAtualY - posObjY);
            }
        }
        return h;
    }

    /**
     * Encontra o índice de um valor em um array.
     *
     * @param array Array a ser buscado.
     * @param valor Valor a ser encontrado.
     * @return O índice do valor, ou -1 se não encontrado.
     */
    private static int findIndex(int[] array, int valor) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valor) return i;
        }
        return -1;
    }

}
