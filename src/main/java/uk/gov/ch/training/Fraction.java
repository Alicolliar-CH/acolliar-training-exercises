package uk.gov.ch.training;

public class Fraction {
    Integer num;
    Integer den;
    Double value;

    Fraction() {
        this.num = 1;
        this.den = 1;
        this.value = 1.0;
    }

    Fraction(Integer num) {
        this.num = num;
        this.den = 1;
        this.value = ((double) num / den);
    }

    Fraction(Integer num, Integer den) {
        this.num = num;
        if (den == 0) {
            throw new IllegalArgumentException("Can not use zero as denominator");
        }
        this.den = den;
        this.value = ((double) num / den);
    }

    Double toDouble() {
        return value;
    }

    String describe() {
        return (num + "/" + den);
    }

    Fraction add(Fraction addFraction) {
        Integer resultDen = den * addFraction.getDen();
        Integer resultNum = (addFraction.getNum() * den) + (num * addFraction.getDen());
        return new Fraction(resultNum, resultDen);
    }

    Fraction multiply(Fraction subFraction) {
        Integer newNum = num * subFraction.getNum();
        Integer newDen = den * subFraction.getDen();
        return new Fraction(newNum, newDen);
    }

    Fraction divide(Fraction divFraction) {
        Integer newNum = num * divFraction.getDen();
        Integer newDen = den * divFraction.getNum();
        return new Fraction(newNum, newDen);
    }

    Fraction subtract(Fraction subtFraction) {
        Integer resultDen = subtFraction.getDen() * den;
        Integer resultNum = (subtFraction.getDen() * num) - (den * subtFraction.getNum());
        return new Fraction(resultNum, resultDen);
    }

    Fraction reduce() {
        Integer gcd = gcd(num, den);
        Integer newNum = num / gcd;
        Integer newDen = den / gcd;
        if (num < 0) {
            newNum *= -1;
            newDen *= -1;
        }
        return new Fraction(newNum, newDen);
    }

    Integer getDen() {
        return den;
    }

    Integer getNum() {
        return num;
    }

    private static Integer gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
