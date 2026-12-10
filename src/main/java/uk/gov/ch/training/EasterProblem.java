package uk.gov.ch.training;

public class EasterProblem {

    /**
     * a = year mod 19
     * b = floor (year / 100)
     * c = year mod 100
     * d = floor (b / 4)
     * e = b mod 4
     * f = floor ((b + 8) / 25)
     * g = floor ((b − f + 1) / 3)
     * h = (19a + b − d − g + 15) mod 30
     * s = floor (c / 4)
     * k = c mod 4
     * q = (32 + 2e + 2s − h − k) mod 7
     * m = floor ((a + 11h + 22q) / 451)
     * month = floor ((h + q − 7m + 114) / 31)
     * day = ((h + q − 7m + 114) mod 31) + 1
     */
    public static int[] findEasterInYear(int year) {
        if (year < 1582 || year > 2999) {
            throw new IllegalArgumentException("Year out of range. Must be between 1582 and 2999");
        }
        int a = year % 19;
        int b = (int) year / 100;
        int c = year % 100;
        int d = (int) b / 4;
        int e = b % 4;
        int f = (int) ((b + 8) / 25);
        int g = (int) ((b - f + 1) / 3);
        int h = (19 * a + b - d - g + 15) % 30;
        int s = (int) (c / 4);
        int k = c % 4;
        int q = (32 + (2 * e) + (2 * s) - h - k) % 7;
        int m = (int) ((a + 11 * h + 22 * q) / 451);
        int r = (int) (h + q - (7 * m) + 114);
        int month = (int) (r / 31);
        int day = (r % 31) + 1;

        return new int[] { year, month, day };
    }
}
