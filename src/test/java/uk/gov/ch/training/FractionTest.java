package uk.gov.ch.training;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Create a Fraction class
 * (num, den), (num), and () constructors (overloaded constructors) – the empty
 * constructor should define a fraction with a value of 1.0
 * as an extra challenge, also define (double): the greatest common divisor can
 * help with creating a fraction from a double
 * The Fraction class should be immutable
 * Define a describe method to render the fraction as “num/den”
 * Define a toDouble method to render the fraction as a double value num/den
 * Define the following operations
 * add, subtract, multiply, divide
 * because fractions are immutable these will return new fraction instances
 * a method to reduce the fraction
 * because fractions are immutable this will return a new fraction instance
 * you will need to calculate the greatest common divisor for this
 * The sign of the fraction should be held by the numerator
 * The fraction will also have a gcd property that contains the greatest common
 * divisor for the fraction (or 1 if the fraction is already reduced) – NB the
 * gcd is always a positive number
 * Don’t worry about overriding toString, equals and hashCode for now (in case
 * you were worrying...)
 */

public class FractionTest {
    @Test
    void emptyConstructorCreatesAFractionOfOne() {
        Fraction fraction = new Fraction();
        assertEquals(1.0, fraction.toDouble());
        assertEquals(1, fraction.getNum());
        assertEquals(1, fraction.getDen());
    }

    @Test
    void numDenConstructorCreatesTheCorrectFraction() {
        Fraction fraction = new Fraction(1, 2);
        assertEquals(0.5, fraction.toDouble());
        assertEquals(1, fraction.getNum());
        assertEquals(2, fraction.getDen());
    }

    @Test
    void numConstructorCreatesAFractionOverOne() {
        Fraction fraction = new Fraction(2);
        assertEquals(2, fraction.toDouble());
        assertEquals(2, fraction.getNum());
        assertEquals(1, fraction.getDen());
    }

    @Test
    void describeReturnsStringOfFraction() {
        Fraction fraction = new Fraction();
        assertEquals("1/1", fraction.describe());
    }

    @Test
    void throwOnZeroDenominator() {
        assertThrows(IllegalArgumentException.class, () -> new Fraction(1, 0));
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,2,1,2.5,5/2",
            "3,4,9,8,1.875,60/32"
    })
    void addAddsToTheExistingFraction(Integer num1, Integer den1, Integer num2, Integer den2, Double product,
            String describedProduct) {
        Fraction fraction = new Fraction(num1, den1);
        Fraction addFraction = new Fraction(num2, den2);
        Fraction addedFraction = fraction.add(addFraction);
        assertEquals(product, addedFraction.toDouble());
        assertEquals(describedProduct, addedFraction.describe());
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,2,1,-1.5,-3/2",
            "5,1,4,8,4.5,36/8"
    })
    void substractSubtractsFromTheFraction(Integer num1, Integer den1, Integer num2, Integer den2, Double product,
            String describedProduct) {
        Fraction fraction = new Fraction(num1, den1);
        Fraction subFraction = new Fraction(num2, den2);
        Fraction addedFraction = fraction.subtract(subFraction);
        assertEquals(product, addedFraction.toDouble());
        assertEquals(describedProduct, addedFraction.describe());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 2, 1, 1.0, 2/2",
            "1, 4, 4, 2, 0.5, 4/8",
            "-1,2,2,1,-1,-2/2"
    })
    void multiplyMultipliesTheFractionsTogether(Integer num1, Integer den1, Integer num2, Integer den2, Double product,
            String describedProduct) {
        Fraction fraction = new Fraction(num1, den1);
        Fraction multFraction = new Fraction(num2, den2);
        Fraction resultFraction = fraction.multiply(multFraction);
        assertEquals(product, resultFraction.toDouble());
        assertEquals(describedProduct, resultFraction.describe());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 2, 1, 0.25, 1/4",
            "1, 5, 4, 10, 0.5, 10/20",
    })
    void divideDividesTheFractions(Integer num1, Integer den1,
            Integer num2, Integer den2,
            Double product, String describedProduct) {
        Fraction fraction = new Fraction(num1, den1);
        Fraction subFraction = new Fraction(num2, den2);
        Fraction resultFraction = fraction.divide(subFraction);
        assertEquals(product, resultFraction.toDouble());
        assertEquals(describedProduct, resultFraction.describe());
    }

    @ParameterizedTest
    @CsvSource({
            "2,4,1,2",
            "1,3,1,3",
            "4,2,2,1",
            "25,100,1,4",
            "-2,4,-1,2"
    })
    void reduceReducesTheFraction(Integer num, Integer den, Integer reducedNum, Integer reducedDen) {
        Fraction fraction = new Fraction(num, den);
        Fraction reducedFraction = fraction.reduce();
        assertEquals(fraction.toDouble(), reducedFraction.toDouble());
        assertEquals(reducedDen, reducedFraction.getDen());
        assertEquals(reducedNum, reducedFraction.getNum());
    }
}
