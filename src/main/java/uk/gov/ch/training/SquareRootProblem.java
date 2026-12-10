package uk.gov.ch.training;

public class SquareRootProblem {

    public static double newtonsSqrt(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Can not use negative numbers!");
        }
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        double estimate = 1.0;
        while (true) {
            estimate = (estimate + (n / estimate)) / 2;
            double verify = (Math.abs(n - estimate * estimate)) / n;
            if (verify < 0.000001) {
                break;
            }
        }
        return estimate;
    }
}
