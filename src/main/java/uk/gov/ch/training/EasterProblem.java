package uk.gov.ch.training;

import java.time.Year;
import java.util.Scanner;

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
    public static void main(String[] args) {
        System.out.println("Hello.\nWelcome to the Easter Calculator Thing.\nIt gives dates in DD/MM.");
        Scanner in = new Scanner(System.in);
        int curYear = Year.now().getValue();
        while (true) {
            System.out.println("Enter a year to receive the date of Easter");
            try {
                int year = Integer.parseInt(in.nextLine());
                int[] easterDate = findEasterInYear(year);
                String tense;
                if (year > curYear) {
                    tense = "will be";
                } else {
                    tense = "was";
                }
                System.out.format("Easter in %d %s on %d/%d.\n\n", year, tense, easterDate[2], easterDate[1]);
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid integer. Please enter a valid, 4 digit, integer.");
                continue;
            } catch (IllegalArgumentException e) {
                System.out.println("That year is out of range. Please enter a year between 1582 and 2999.");
                continue;
            }
            System.out.println(
                    "If you would like to enter another year, please enter \"y\", anything else will quit the program.");
            String answer = in.nextLine();
            if (!answer.equals("y") && !answer.equals("Y")) {
                break;
            }
        }
        in.close();
    }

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
