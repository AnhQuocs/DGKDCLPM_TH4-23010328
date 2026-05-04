package com.whiteboxtesting;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit Test Suite for MathUtils - White Box Testing
 * Designed to achieve 100% statement coverage and 100% branch coverage
 */
public class MathUtilsTest {

    @Before
    public void setUp() {
        // Setup before each test if needed
    }

    // ==================== Rectangle Perimeter Tests ====================

    @Test
    public void testCalculateRectanglePerimeterNormal() {
        double perimeter = MathUtils.calculateRectanglePerimeter(5, 3);
        assertEquals(16.0, perimeter, 0.001);
    }

    @Test
    public void testCalculateRectanglePerimeterSquare() {
        double perimeter = MathUtils.calculateRectanglePerimeter(4, 4);
        assertEquals(16.0, perimeter, 0.001);
    }

    @Test
    public void testCalculateRectanglePerimeterDecimal() {
        double perimeter = MathUtils.calculateRectanglePerimeter(2.5, 1.5);
        assertEquals(8.0, perimeter, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectanglePerimeterNegativeLength() {
        MathUtils.calculateRectanglePerimeter(-5, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectanglePerimeterNegativeWidth() {
        MathUtils.calculateRectanglePerimeter(5, -3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectanglePerimeterZeroLength() {
        MathUtils.calculateRectanglePerimeter(0, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectanglePerimeterZeroWidth() {
        MathUtils.calculateRectanglePerimeter(5, 0);
    }

    // ==================== Rectangle Area Tests ====================

    @Test
    public void testCalculateRectangleAreaNormal() {
        double area = MathUtils.calculateRectangleArea(5, 3);
        assertEquals(15.0, area, 0.001);
    }

    @Test
    public void testCalculateRectangleAreaSquare() {
        double area = MathUtils.calculateRectangleArea(4, 4);
        assertEquals(16.0, area, 0.001);
    }

    @Test
    public void testCalculateRectangleAreaDecimal() {
        double area = MathUtils.calculateRectangleArea(2.5, 2);
        assertEquals(5.0, area, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectangleAreaNegativeLength() {
        MathUtils.calculateRectangleArea(-5, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectangleAreaNegativeWidth() {
        MathUtils.calculateRectangleArea(5, -3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectangleAreaZeroLength() {
        MathUtils.calculateRectangleArea(0, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateRectangleAreaZeroWidth() {
        MathUtils.calculateRectangleArea(5, 0);
    }

    // ==================== Quadratic Equation Tests ====================

    @Test(expected = IllegalArgumentException.class)
    public void testSolveQuadraticEquationZeroA() {
        MathUtils.solveQuadraticEquation(0, 2, 1);
    }

    @Test
    public void testSolveQuadraticEquationTwoRealRoots() {
        // x^2 - 5x + 6 = 0 has roots 2 and 3
        double[] roots = MathUtils.solveQuadraticEquation(1, -5, 6);
        assertEquals(3.0, roots[0], 0.001);
        assertEquals(2.0, roots[1], 0.001);
    }

    @Test
    public void testSolveQuadraticEquationOneDoubleRoot() {
        // x^2 - 4x + 4 = 0 has double root 2
        double[] roots = MathUtils.solveQuadraticEquation(1, -4, 4);
        assertEquals(2.0, roots[0], 0.001);
        assertEquals(2.0, roots[1], 0.001);
    }

    @Test
    public void testSolveQuadraticEquationNoRealRoots() {
        // x^2 + x + 1 = 0 has no real roots
        double[] roots = MathUtils.solveQuadraticEquation(1, 1, 1);
        assertTrue(Double.isNaN(roots[0]));
        assertTrue(Double.isNaN(roots[1]));
    }

    @Test
    public void testSolveQuadraticEquationNegativeA() {
        // -x^2 + 5x - 6 = 0 has roots 2 and 3
        double[] roots = MathUtils.solveQuadraticEquation(-1, 5, -6);
        assertEquals(2.0, roots[0], 0.001);
        assertEquals(3.0, roots[1], 0.001);
    }

    @Test
    public void testSolveQuadraticEquationZeroC() {
        // x^2 - 5x = 0 has roots 0 and 5
        double[] roots = MathUtils.solveQuadraticEquation(1, -5, 0);
        assertEquals(5.0, roots[0], 0.001);
        assertEquals(0.0, roots[1], 0.001);
    }

    // ==================== Days in Month Tests ====================

    @Test
    public void testGetDaysInMonthJanuary() {
        assertEquals(31, MathUtils.getDaysInMonth(1, 2024));
    }

    @Test
    public void testGetDaysInMonthFebruaryLeapYear() {
        assertEquals(29, MathUtils.getDaysInMonth(2, 2020));
    }

    @Test
    public void testGetDaysInMonthFebruaryNonLeapYear() {
        assertEquals(28, MathUtils.getDaysInMonth(2, 2021));
    }

    @Test
    public void testGetDaysInMonthFebruaryLeapYear400() {
        // Year divisible by 400
        assertEquals(29, MathUtils.getDaysInMonth(2, 2000));
    }

    @Test
    public void testGetDaysInMonthFebruaryNonLeapYear100() {
        // Year divisible by 100 but not 400
        assertEquals(28, MathUtils.getDaysInMonth(2, 1900));
    }

    @Test
    public void testGetDaysInMonthMarch() {
        assertEquals(31, MathUtils.getDaysInMonth(3, 2024));
    }

    @Test
    public void testGetDaysInMonthApril() {
        assertEquals(30, MathUtils.getDaysInMonth(4, 2024));
    }

    @Test
    public void testGetDaysInMonthMay() {
        assertEquals(31, MathUtils.getDaysInMonth(5, 2024));
    }

    @Test
    public void testGetDaysInMonthJune() {
        assertEquals(30, MathUtils.getDaysInMonth(6, 2024));
    }

    @Test
    public void testGetDaysInMonthJuly() {
        assertEquals(31, MathUtils.getDaysInMonth(7, 2024));
    }

    @Test
    public void testGetDaysInMonthAugust() {
        assertEquals(31, MathUtils.getDaysInMonth(8, 2024));
    }

    @Test
    public void testGetDaysInMonthSeptember() {
        assertEquals(30, MathUtils.getDaysInMonth(9, 2024));
    }

    @Test
    public void testGetDaysInMonthOctober() {
        assertEquals(31, MathUtils.getDaysInMonth(10, 2024));
    }

    @Test
    public void testGetDaysInMonthNovember() {
        assertEquals(30, MathUtils.getDaysInMonth(11, 2024));
    }

    @Test
    public void testGetDaysInMonthDecember() {
        assertEquals(31, MathUtils.getDaysInMonth(12, 2024));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetDaysInMonthInvalidMonthZero() {
        MathUtils.getDaysInMonth(0, 2024);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetDaysInMonthInvalidMonthThirteen() {
        MathUtils.getDaysInMonth(13, 2024);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetDaysInMonthInvalidMonthNegative() {
        MathUtils.getDaysInMonth(-1, 2024);
    }

    // ==================== Prime Number Tests ====================

    @Test
    public void testIsPrimeTwo() {
        assertTrue(MathUtils.isPrime(2));
    }

    @Test
    public void testIsPrimeThree() {
        assertTrue(MathUtils.isPrime(3));
    }

    @Test
    public void testIsPrimeFive() {
        assertTrue(MathUtils.isPrime(5));
    }

    @Test
    public void testIsPrimeSeventeen() {
        assertTrue(MathUtils.isPrime(17));
    }

    @Test
    public void testIsPrimeLarge() {
        assertTrue(MathUtils.isPrime(97));
    }

    @Test
    public void testIsPrimeFour() {
        assertFalse(MathUtils.isPrime(4));
    }

    @Test
    public void testIsPrimeSix() {
        assertFalse(MathUtils.isPrime(6));
    }

    @Test
    public void testIsPrimeNine() {
        assertFalse(MathUtils.isPrime(9));
    }

    @Test
    public void testIsPrimeEven() {
        assertFalse(MathUtils.isPrime(100));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIsPrimeOne() {
        MathUtils.isPrime(1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIsPrimeZero() {
        MathUtils.isPrime(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIsPrimeNegative() {
        MathUtils.isPrime(-5);
    }

    // ==================== Alternating Sum Tests ====================

    @Test
    public void testCalculateAlternatingSumZero() {
        assertEquals(0, MathUtils.calculateAlternatingSum(0));
    }

    @Test
    public void testCalculateAlternatingSumOne() {
        assertEquals(1, MathUtils.calculateAlternatingSum(1));
    }

    @Test
    public void testCalculateAlternatingSumTwo() {
        assertEquals(-1, MathUtils.calculateAlternatingSum(2)); // 1 - 2
    }

    @Test
    public void testCalculateAlternatingSumThree() {
        assertEquals(2, MathUtils.calculateAlternatingSum(3)); // 1 - 2 + 3
    }

    @Test
    public void testCalculateAlternatingSumFour() {
        assertEquals(-2, MathUtils.calculateAlternatingSum(4)); // 1 - 2 + 3 - 4
    }

    @Test
    public void testCalculateAlternatingSumFive() {
        assertEquals(3, MathUtils.calculateAlternatingSum(5)); // 1 - 2 + 3 - 4 + 5
    }

    @Test
    public void testCalculateAlternatingSumTen() {
        assertEquals(-5, MathUtils.calculateAlternatingSum(10)); // 1-2+3-4+5-6+7-8+9-10
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateAlternatingSumNegative() {
        MathUtils.calculateAlternatingSum(-5);
    }

    // ==================== GCD Tests ====================

    @Test
    public void testFindGCDNormal() {
        assertEquals(6, MathUtils.findGCD(48, 18));
    }

    @Test
    public void testFindGCDSameNumbers() {
        assertEquals(5, MathUtils.findGCD(5, 5));
    }

    @Test
    public void testFindGCDOneIsOne() {
        assertEquals(1, MathUtils.findGCD(1, 5));
    }

    @Test
    public void testFindGCDOneAndOne() {
        assertEquals(1, MathUtils.findGCD(1, 1));
    }

    @Test
    public void testFindGCDCoprime() {
        assertEquals(1, MathUtils.findGCD(7, 11));
    }

    @Test
    public void testFindGCDDivisible() {
        assertEquals(5, MathUtils.findGCD(25, 5));
    }

    @Test
    public void testFindGCDNegativeA() {
        assertEquals(6, MathUtils.findGCD(-48, 18));
    }

    @Test
    public void testFindGCDNegativeB() {
        assertEquals(6, MathUtils.findGCD(48, -18));
    }

    @Test
    public void testFindGCDNegativeBoth() {
        assertEquals(6, MathUtils.findGCD(-48, -18));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFindGCDBothZero() {
        MathUtils.findGCD(0, 0);
    }

    @Test
    public void testFindGCDFirstZero() {
        assertEquals(5, MathUtils.findGCD(0, 5));
    }

    @Test
    public void testFindGCDSecondZero() {
        assertEquals(5, MathUtils.findGCD(5, 0));
    }

    // ==================== Factorial Tests ====================

    @Test
    public void testFactorialZero() {
        assertEquals(1, MathUtils.factorial(0));
    }

    @Test
    public void testFactorialOne() {
        assertEquals(1, MathUtils.factorial(1));
    }

    @Test
    public void testFactorialTwo() {
        assertEquals(2, MathUtils.factorial(2));
    }

    @Test
    public void testFactorialFive() {
        assertEquals(120, MathUtils.factorial(5));
    }

    @Test
    public void testFactorialTen() {
        assertEquals(3628800, MathUtils.factorial(10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFactorialNegative() {
        MathUtils.factorial(-1);
    }

    @Test(expected = ArithmeticException.class)
    public void testFactorialLargeNumber() {
        // Factorial will overflow
        MathUtils.factorial(25);
    }

    // ==================== Sum of Factorials Tests ====================

    @Test
    public void testCalculateSumOfFactorialsZero() {
        assertEquals(0, MathUtils.calculateSumOfFactorials(0));
    }

    @Test
    public void testCalculateSumOfFactorialsOne() {
        assertEquals(1, MathUtils.calculateSumOfFactorials(1)); // 1!
    }

    @Test
    public void testCalculateSumOfFactorialsTwo() {
        assertEquals(3, MathUtils.calculateSumOfFactorials(2)); // 1! + 2!
    }

    @Test
    public void testCalculateSumOfFactorialsThree() {
        assertEquals(9, MathUtils.calculateSumOfFactorials(3)); // 1! + 2! + 3!
    }

    @Test
    public void testCalculateSumOfFactorialsFive() {
        assertEquals(153, MathUtils.calculateSumOfFactorials(5)); // 1! + 2! + 3! + 4! + 5!
    }

    @Test
    public void testCalculateSumOfFactorialsNine() {
        // 1! + 2! + 3! + 4! + 5! + 6! + 7! + 8! + 9!
        assertEquals(409113, MathUtils.calculateSumOfFactorials(9));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateSumOfFactorialsNegative() {
        MathUtils.calculateSumOfFactorials(-1);
    }

    @Test(expected = ArithmeticException.class)
    public void testCalculateSumOfFactorialsOverflow() {
        // Will cause overflow when calculating factorial
        MathUtils.calculateSumOfFactorials(25);
    }
}
