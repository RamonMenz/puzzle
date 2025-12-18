package br.feevale.puzzle;

import br.feevale.puzzle.enums.MensagemErro;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstadoPuzzleTest {

    @Test
    @DisplayName("Não deve lançar exceção se o puzzle for válido e solucionável")
    void deveValidarPuzzleValido() {
        String estado = "123456780";
        assertDoesNotThrow(() -> EstadoPuzzle.validarPuzzle(estado));
    }

    @Test
    @DisplayName("Deve lançar exceção se o puzzle for null")
    void deveLancarExcecaoSePuzzleForNull() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                EstadoPuzzle.validarPuzzle(null));
        assertEquals(MensagemErro.TAMANHO_INVALIDO.texto(), ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção se o puzzle não tiver 9 caracteres")
    void deveLancarExcecaoSePuzzleNaoTiver9Caracteres() {
        String estado = "12345678";
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                EstadoPuzzle.validarPuzzle(estado));
        assertEquals(MensagemErro.TAMANHO_INVALIDO.texto(), ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção se houver caractere não numérico")
    void deveLancarExcecaoSeHouverCaractereInvalido() {
        String estado = "12345a780";
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                EstadoPuzzle.validarPuzzle(estado));
        assertEquals(MensagemErro.NAO_E_DIGITO.texto(), ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção se houver dígito fora do intervalo 0-8")
    void deveLancarExcecaoSeHouverDigitoForaDoIntervalo() {
        String estado = "123456789";
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                EstadoPuzzle.validarPuzzle(estado));
        assertEquals(MensagemErro.DIGITO_FORA_DO_INTERVALO.texto(9), ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção se houver dígito repetido")
    void deveLancarExcecaoSeHouverDigitoRepetido() {
        String estado = "112345678";
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                EstadoPuzzle.validarPuzzle(estado));
        assertEquals(MensagemErro.DIGITO_REPETIDO.texto(1), ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção se o puzzle tiver inversões ímpares (não solucionável)")
    void deveLancarExcecaoSeInversoesForemImpares() {
        String estado = "281043765";
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                EstadoPuzzle.validarPuzzle(estado));
        assertEquals(MensagemErro.PUZZLE_IMPOSSIVEL.texto(11), ex.getMessage());
    }

}
