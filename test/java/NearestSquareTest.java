import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NearestSquareTest {

    private NearestSquare calculator;

    @BeforeEach
    public void setUp() {
        // Inicializa a classe auxiliar antes de cada teste
        calculator = new NearestSquare();
    }

    @ParameterizedTest
    @DisplayName("Deve retornar o quadrado perfeito mais próximo do número fornecido")
    @CsvSource({
            "1, 1",       // Teste base
            "2, 1",       // Arredonda para baixo
            "10, 9",      // Arredonda para baixo
            "111, 121",   // Exemplo do enunciado
            "144, 144",   // Já é um quadrado perfeito
            "9999, 10000" // Número maior
    })
    public void testNearestSq(long input, long expectedOutput) {
        assertEquals(expectedOutput, calculator.nearestSq(input),
                "Falhou para o valor de entrada: " + input);
    }
}