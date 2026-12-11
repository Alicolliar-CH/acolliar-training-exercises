package uk.gov.ch.training;

public class Fraction {
    Integer num;
    Integer den;
    Double value;
    Integer gcd;

    Fraction() {
        this.num = 1;
        this.den = 1;
        this.value = 1.0;
    }

    Fraction(Integer num) {
        this.num = num;
        this.den = 1;
        this.value = (num.doubleValue() / den.doubleValue());
    }

    Fraction(Integer num, Integer den) {
        this.num = num;
        this.den = den;
        this.value = (num.doubleValue() / den.doubleValue());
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
        Integer resultNum = (subtFraction.getDen() * num) - (subtFraction.getNum() * den);
        return new Fraction(resultNum, resultDen);
    }

    Integer getDen() {
        return den;
    }

    Integer getNum() {
        return num;
    }
}
