package uk.gov.ch.training;

import static uk.gov.ch.training.SquareRootProblem.newtonsSqrt;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * SquareRootProblemTests
 */
public class SquareRootProblemTests {

    @Test
    void noThrowIfInputIsAPositiveOrZeroInteger() {
        int passingNumber = 9;
        int zero = 0;
        assertDoesNotThrow(() -> newtonsSqrt(Integer.MAX_VALUE));
        assertDoesNotThrow(() -> newtonsSqrt(passingNumber));
        assertDoesNotThrow(() -> newtonsSqrt(zero));

    }

    @Test
    void throwIfInputIsNotAPositiveInteger() {
        int negativeNumber = -9;
        assertThrows(IllegalArgumentException.class, () -> newtonsSqrt(negativeNumber));
        assertThrows(IllegalArgumentException.class, () -> newtonsSqrt(Integer.MIN_VALUE));
    }

    @Test
    void correctlyHandlesZeroAndOne() {
        assertEquals(0, newtonsSqrt(0));
        assertEquals(1, newtonsSqrt(1));
    }

    @ParameterizedTest
    @CsvSource({
            "4",
            "9",
            "16",
            "49",
            "100"
    })
    void correctlyCalculateSqrts(int input) {
        double producedOutput = newtonsSqrt(input);
        assertTrue(((Math.abs(input - producedOutput * producedOutput)) / input) < 0.000001);
        // assertEquals(expectedOutput, producedOutput);
    }
}