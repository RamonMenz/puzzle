package br.feevale.puzzle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static br.feevale.puzzle.enums.MensagemErro.*;

/**
 * Representa um estado do quebra-cabeça 8-puzzle.
 *
 * <p>Cada estado armazena o tabuleiro atual, a posição do espaço vazio, o custo para alcançá-lo,
 * e uma referência ao estado pai para reconstrução do caminho.</p>
 * 
 * <p>Os movimentos possíveis para o espaço vazio (0) são: [-1, 1, -3, 3]
 * - respectivamente esquerda, direita, cima, baixo.</p>
 *
 * <p>O estado objetivo é considerado como: [1, 2, 3, 4, 0, 5, 6, 7, 8]
 * - com o espaço vazio (0) no centro.</p>
 */
public class EstadoPuzzle {

    private final int[] quadro;
    private final int indiceVazio;
    private final EstadoPuzzle pai;
    private final int custo;
    private static final int[] MOVIMENTOS = {-1, 1, -3, 3};
    private static final int[] OBJETIVO = {1, 2, 3, 4, 0, 5, 6, 7, 8};

    /**
     * Construtor usado para gerar filhos a partir de um estado pai.
     * 
     * @param quadro Vetor representando o estado do tabuleiro
     * @param indiceVazio Índice da posição do espaço vazio (0)
     * @param pai Estado pai
     */
    public EstadoPuzzle(final int[] quadro, final int indiceVazio, final EstadoPuzzle pai) {
        this.quadro = quadro.clone();
        this.indiceVazio = indiceVazio;
        this.pai = pai;
        this.custo = pai.custo + 1;
    }

    /**
     * Construtor usado para criar o estado inicial a partir de uma {@code String}.
     * 
     * @param estadoPuzzleString {@code String} de 9 dígitos representando o puzzle, ex: "012345678"
     * @throws IllegalArgumentException se a {@code String} for inválida ou o puzzle for impossível
     */
    public EstadoPuzzle(final String estadoPuzzleString) throws IllegalArgumentException {
        validarPuzzle(estadoPuzzleString);

        int[] quadro = new int[9];
        int indiceVazio = -1;

        for (int i = 0; i < 9; i++) {
            quadro[i] = Character.getNumericValue(estadoPuzzleString.charAt(i));
            if (quadro[i] == 0) {
                indiceVazio = i;
            }
        }

        this.quadro = quadro.clone();
        this.indiceVazio = indiceVazio;
        this.pai = null;
        this.custo = 0;
    }

    /**
     * Valida a {@code String} do puzzle verificando tamanho, dígitos válidos,
     * duplicações e a quantidade de inversões.
     *
     * @param estadoPuzzleString {@code String} do puzzle
     * @throws IllegalArgumentException se a {@code String} for inválida ou representar um puzzle impossível
     */
    public static void validarPuzzle(final String estadoPuzzleString) throws IllegalArgumentException {
        if (estadoPuzzleString == null || estadoPuzzleString.length() != 9) {
            throw new IllegalArgumentException(TAMANHO_INVALIDO.texto());
        }

        int[] numeros = new int[9];
        boolean[] vistos = new boolean[9];

        for (int i = 0; i < 9; i++) {
            char c = estadoPuzzleString.charAt(i);
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException(NAO_E_DIGITO.texto());
            }

            int valor = Character.getNumericValue(c);
            if (valor < 0 || valor > 8) {
                throw new IllegalArgumentException(DIGITO_FORA_DO_INTERVALO.texto(valor));
            }

            if (vistos[valor]) {
                throw new IllegalArgumentException(DIGITO_REPETIDO.texto(valor));
            }

            vistos[valor] = true;
            numeros[i] = valor;
        }

        int inversoes = 0;
        for (int i = 0; i < 9; i++) {
            if (numeros[i] == 0) continue;
            for (int j = i + 1; j < 9; j++) {
                if (numeros[j] == 0) continue;
                if (numeros[i] > numeros[j]) inversoes++;
            }
        }

        if (inversoes % 2 != 0) {
            throw new IllegalArgumentException(PUZZLE_IMPOSSIVEL.texto(inversoes));
        }
    }

    /**
     * Verifica se este estado é igual ao estado objetivo.
     * 
     * @return {@code true} se o estado atual for igual ao objetivo, caso contrário, {@code false}
     */
    public boolean igualAoObjetivo() {
        return Arrays.equals(this.quadro, OBJETIVO);
    }

    /**
     * Gera e retorna todos os filhos válidos (movimentos possíveis) do estado atual.
     * 
     * @return Lista de estados filhos
     */
    public List<EstadoPuzzle> gerarFilhos() {
        List<EstadoPuzzle> filhos = new ArrayList<>();

        for (int movimento : MOVIMENTOS) {
            int novoIndiceVazio = indiceVazio + movimento;

            if (novoIndiceVazio >= 0 && novoIndiceVazio <= 8 &&
                (movimento == -1 && indiceVazio % 3 > 0 ||
                 movimento == 1 && indiceVazio % 3 < 2 ||
                 movimento == -3 || movimento == 3)) {

                int[] novoQuadro = this.quadro.clone();
                novoQuadro[indiceVazio] = novoQuadro[novoIndiceVazio];
                novoQuadro[novoIndiceVazio] = 0;
                filhos.add(new EstadoPuzzle(novoQuadro, novoIndiceVazio, this));
            }
        }
        return filhos;
    }

    /**
     * @return Vetor representando o estado do tabuleiro
     */
    public int[] getQuadro() {
        return quadro;
    }

    /**
     * @return Custo acumulado do estado desde o estado inicial
     */
    public int getCusto() {
        return custo;
    }

    /**
     * @return Vetor representando o estado objetivo do puzzle
     */
    public static int[] getObjetivo() {
        return OBJETIVO;
    }

    /**
     * Imprime o caminho do estado inicial até o estado atual.
     * 
     * @param linha {@code true} para exibir em linha única, {@code false} para formato 3x3
     */
    public void imprimirCaminho(final boolean linha) {
        if (this.pai != null) this.pai.imprimirCaminho(linha);
        imprimir(linha);
    }

    /**
     * Imprime o estado atual em formato linha única ou tabular.
     * 
     * @param linha {@code true} para linha única, {@code false} para 3x3
     */
    private void imprimir(final boolean linha) {
        if (linha) {
            System.out.println(this);
            return;
        }

        for (int i = 0; i < 9; i++) {
            System.out.print(quadro[i] == 0 ? "  " : quadro[i] + " ");
            if (i % 3 == 2) System.out.println();
        }
        System.out.println();
    }

    /**
     * Retorna a representação em {@code String} do estado no formato: [1, 2, 3, 4, 0, 5, 6, 7, 8]
     */
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.format("[%d", quadro[0]));

        for (int i = 1; i < 9; i++)
            stringBuilder.append(String.format(", %d", quadro[i]));
        stringBuilder.append("]");

        return stringBuilder.toString();
    }

    /**
     * Compara dois estados com base apenas na configuração do tabuleiro.
     * 
     * @param object Outro objeto
     * @return {@code true} se o tabuleiro for igual, caso contrário, {@code false}
     */
    @Override
    public boolean equals(final Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        EstadoPuzzle puzzle = (EstadoPuzzle) object;
        return Arrays.equals(this.quadro, puzzle.quadro);
    }

    /**
     * Retorna o hash com base na configuração do tabuleiro.
     * 
     * @return código hash
     */
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.quadro);
    }

}
