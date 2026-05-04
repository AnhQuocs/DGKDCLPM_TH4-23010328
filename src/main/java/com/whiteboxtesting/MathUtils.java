package com.whiteboxtesting;

/**
 * Utility class for mathematical functions used in white-box testing
 */
public class MathUtils {

    /**
     * Calculate the perimeter of a rectangle
     * 
     * @param length the length of the rectangle
     * @param width  the width of the rectangle
     * @return the perimeter of the rectangle
     * @throws IllegalArgumentException if length or width is negative or zero
     */
    public static double calculateRectanglePerimeter(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Length and width must be positive");
        }
        return 2 * (length + width);
    }

    /**
     * Calculate the area of a rectangle
     * 
     * @param length the length of the rectangle
     * @param width  the width of the rectangle
     * @return the area of the rectangle
     * @throws IllegalArgumentException if length or width is negative or zero
     */
    public static double calculateRectangleArea(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Length and width must be positive");
        }
        return length * width;
    }

    /**
     * Solve quadratic equation ax^2 + bx + c = 0
     * 
     * @param a coefficient of x^2
     * @param b coefficient of x
     * @param c constant term
     * @return array of roots [root1, root2], or null/special values based on
     *         discriminant
     * @throws IllegalArgumentException if a is zero
     */
    public static double[] solveQuadraticEquation(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("Coefficient a must not be zero");
        }

        double discriminant = b * b - 4 * a * c;

        if (discriminant < 0) {
            return new double[] { Double.NaN, Double.NaN }; // No real roots
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            return new double[] { root, root }; // One double root
        } else {
            double sqrtDiscriminant = Math.sqrt(discriminant);
            double root1 = (-b + sqrtDiscriminant) / (2 * a);
            double root2 = (-b - sqrtDiscriminant) / (2 * a);
            return new double[] { root1, root2 }; // Two distinct roots
        }
    }

    /**
     * Get the number of days in a month
     * 
     * @param month the month (1-12)
     * @param year  the year
     * @return the number of days in the month
     * @throws IllegalArgumentException if month is invalid
     */
    public static int getDaysInMonth(int month, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }

        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                throw new IllegalArgumentException("Invalid month");
        }
    }

    /**
     * Check if a year is a leap year
     * 
     * @param year the year to check
     * @return true if the year is a leap year, false otherwise
     */
    private static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    /**
     * Check if a number is prime
     * 
     * @param n the number to check
     * @return true if n is prime, false otherwise
     * @throws IllegalArgumentException if n is less than 2
     */
    public static boolean isPrime(int n) {
        if (n < 2) {
            throw new IllegalArgumentException("Number must be at least 2");
        }

        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calculate sum S = 1 - 2 + 3 - 4 + ... ± n
     * 
     * @param n the upper limit
     * @return the calculated sum
     * @throws IllegalArgumentException if n is negative
     */
    public static long calculateAlternatingSum(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }

        long sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) {
                sum += i;
            } else {
                sum -= i;
            }
        }
        return sum;
    }

    /**
     * Calculate the Greatest Common Divisor (GCD) of two numbers using Euclidean
     * algorithm
     * 
     * @param a the first number
     * @param b the second number
     * @return the GCD of a and b
     * @throws IllegalArgumentException if either a or b is zero
     */
    public static int findGCD(int a, int b) {
        if (a == 0 && b == 0) {
            throw new IllegalArgumentException("At least one number must be non-zero");
        }

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Calculate factorial of n
     * 
     * @param n the number to calculate factorial for
     * @return the factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n == 0 || n == 1) {
            return 1;
        }

        long result = 1;
        for (int i = 2; i <= n; i++) {
            if (result > Long.MAX_VALUE / i) {
                throw new ArithmeticException("Factorial overflow for n = " + n);
            }
            result *= i;
        }
        return result;
    }

    /**
     * Calculate sum of factorials S = 1! + 2! + 3! + ... + n!
     * 
     * @param n the upper limit
     * @return the sum of factorials
     * @throws IllegalArgumentException if n is negative
     * @throws ArithmeticException      if factorial overflows
     */
    public static long calculateSumOfFactorials(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }

        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += factorial(i);
        }
        return sum;
    }
}
