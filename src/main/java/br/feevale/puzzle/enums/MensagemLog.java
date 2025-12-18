package br.feevale.puzzle.enums;

/**
 * Enumeração que representa mensagens de log utilizadas durante a execução
 * dos algoritmos de busca no puzzle.
 * 
 * <p>Cada constante da enum contém uma mensagem específica que pode ser exibida
 * no console para informar o estado ou progresso da execução.</p>
 */
public enum MensagemLog {

    BUSCA_EM_LARGURA_INICIADA("Execução da Busca em Largura iniciada!"),
    BUSCA_PELA_MELHOR_ESCOLHA_INICIADA("Execução da Busca pela Melhor Escolha iniciada!"),
    CAMINHO("Caminho até o objetivo:");

    private final String mensagem;

    /**
     * Construtor da enumeração que associa uma mensagem a cada constante.
     *
     * @param mensagem A mensagem descritiva correspondente à constante.
     */
    MensagemLog(final String mensagem) {
        this.mensagem = mensagem;
    }

    /**
     * Exibe a mensagem associada à constante no console.
     */
    public void log() {
        System.out.println(this.mensagem);
    }

}
