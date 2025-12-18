package br.feevale.puzzle.enums;

/**
 * Enumeração que representa mensagens de erro específicas relacionadas à validação
 * e resolução do estado do puzzle.
 *
 * <p>Cada constante define uma mensagem descritiva e se aceita ou não um valor dinâmico
 * para formatação com {@code String.format}.</p>
 */
public enum MensagemErro {

    TAMANHO_INVALIDO("O estado do puzzle deve conter exatamente 9 dígitos.", false),
    NAO_E_DIGITO("O estado do puzzle deve conter apenas dígitos numéricos.", false),
    DIGITO_FORA_DO_INTERVALO("Cada dígito deve estar entre 0 e 8. Encontrado: %d", true),
    DIGITO_REPETIDO("Dígito repetido detectado: %d", true),
    PUZZLE_IMPOSSIVEL("Este estado do Puzzle não é solucionável (inversões ímpares: %d).", true),
    NAO_SOLUCIONADO("Não foi possível solucionar este estado do Puzzle.", false);

    private final String mensagem;
    private final boolean aceitaValor;

    /**
     * Construtor da enumeração.
     *
     * @param mensagem A mensagem de erro associada.
     * @param aceitaValor Indica se a mensagem aceita um valor dinâmico para formatação.
     */
    MensagemErro(final String mensagem, final boolean aceitaValor) {
        this.mensagem = mensagem;
        this.aceitaValor = aceitaValor;
    }

    /**
     * Retorna a mensagem de erro quando ela não exige um valor para formatação.
     *
     * @return A mensagem de erro estática.
     * @throws IllegalStateException Se a mensagem requer um valor para ser formatada.
     */
    public String texto() {
        if (aceitaValor)
            throw new IllegalStateException("Este texto requer um valor. Use texto(int valor) em vez de texto().");
        return mensagem;
    }

    /**
     * Retorna a mensagem de erro formatada com o valor fornecido, se aplicável.
     *
     * @param valor O valor a ser inserido na mensagem.
     * @return A mensagem de erro formatada.
     */
    public String texto(final int valor) {
        if (!aceitaValor) return texto();
        return String.format(mensagem, valor);
    }

}
