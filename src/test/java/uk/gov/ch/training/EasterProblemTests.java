package uk.gov.ch.training;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static uk.gov.ch.training.EasterProblem.findEasterInYear;

class EasterProblemTests {
    @Test
    public void recognisesOutOfRangeYears() {
        int inRangeYear = 2003;
        int outOfRangeYear = 3000;
        int topBoundYear = 2999;
        int bottomBoundYear = 1582;
        assertDoesNotThrow(() -> findEasterInYear(inRangeYear));
        assertDoesNotThrow(() -> findEasterInYear(topBoundYear));
        assertDoesNotThrow(() -> findEasterInYear(bottomBoundYear));
        assertThrows(IllegalArgumentException.class, () -> findEasterInYear(outOfRangeYear));
    }

    @ParameterizedTest
    @CsvSource({
            "2017, 4, 16",
            "1973, 4, 22",
            "1978, 3, 26",
            "2040, 4, 1",
            "1789, 4, 12",
            "1861, 3, 31"
    })
    public void correctlyFindsEasterInYear(int year, int month, int day) {
        int[] returnEaster = findEasterInYear(year);
        assertEquals(month, returnEaster[1]);
        assertEquals(day, returnEaster[2]);
    }
}
