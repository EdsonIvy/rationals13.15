import java.math.*;
import java.util.Scanner;

public class rationals {
    public static void main(String[] args) {
        // Prompt the user to enter two Rational numbers
        Scanner input = new Scanner(System.in);
        System.out.print("Enter rational r1 with numerator and denominator separated by a space: ");
        String n1 = input.next();
        String d1 = input.next();
        System.out.print("Enter rational r2 with numerator and denominator separated by a space: ");
        String n2 = input.next();
        String d2 = input.next();

        // Create two rational numbers r1 and r2 from user input (numerator and denominator)
        RationalBigInteger r1 = new RationalBigInteger(new BigInteger(n1), new BigInteger(d1));
        RationalBigInteger r2 = new RationalBigInteger(new BigInteger(n2), new BigInteger(d2));

        // Display results
        System.out.println(r1 + " + " + r2 + " = " + r1.add(r2));
        System.out.println(r1 + " - " + r2 + " = " + r1.subtract(r2));
        System.out.println(r1 + " * " + r2 + " = " + r1.multiply(r2));
        System.out.println(r1 + " / " + r2 + " = " + r1.divide(r2));
        System.out.println(r2 + " is " + r2.doubleValue());
    }
}
// RationalBigInteger extends the abstract class
// must implement the abstract methods: intValue(), longValue(), floatValue(), doubleValue()
class RationalBigInteger extends Number implements Comparable<RationalBigInteger> {
    private BigInteger numerator = BigInteger.ZERO;
    private BigInteger denominator = BigInteger.ONE;

    // Constructors
    // Default constructor sets the rational number to 0/1.
    public RationalBigInteger() {
        this(BigInteger.ZERO, BigInteger.ONE);
    }
    //Constructor with numerator and denominator simplifies the fraction by using gcd() and makes sures that the denominator is positive.
    public RationalBigInteger(BigInteger numerator, BigInteger denominator) {
        BigInteger gcd = numerator.gcd(denominator);
        this.numerator = denominator.signum() < 0 ? numerator.negate().divide(gcd) : numerator.divide(gcd);
        this.denominator = denominator.abs().divide(gcd);
    }

    // find all arithmethic solutions
    public RationalBigInteger add(RationalBigInteger second) {
        BigInteger num = numerator.multiply(second.denominator).add(second.numerator.multiply(denominator));
        BigInteger den = denominator.multiply(second.denominator);
        return new RationalBigInteger(num, den);
    }

    public RationalBigInteger subtract(RationalBigInteger second) {
        BigInteger num = numerator.multiply(second.denominator).subtract(second.numerator.multiply(denominator));
        BigInteger den = denominator.multiply(second.denominator);
        return new RationalBigInteger(num, den);
    }

    public RationalBigInteger multiply(RationalBigInteger second) {
        BigInteger num = numerator.multiply(second.numerator);
        BigInteger den = denominator.multiply(second.denominator);
        return new RationalBigInteger(num, den);
    }

    public RationalBigInteger divide(RationalBigInteger second) {
        BigInteger num = numerator.multiply(second.denominator);
        BigInteger den = denominator.multiply(second.numerator);
        return new RationalBigInteger(num, den);
    }

    // Override methods from Number
    @Override
    public int intValue() { return (int) doubleValue(); }

    @Override
    public long longValue() { return (long) doubleValue(); }

    @Override
    public float floatValue() { return (float) doubleValue(); }

    @Override
    public double doubleValue() {
        return new BigDecimal(numerator).divide(new BigDecimal(denominator), 10, RoundingMode.HALF_UP).doubleValue();
    }

    @Override
    public String toString() {
        if (denominator.equals(BigInteger.ONE)) return numerator.toString();
        return numerator + "/" + denominator;
    }

    // Comparable
    @Override
    public int compareTo(RationalBigInteger o) {
        BigInteger lhs = numerator.multiply(o.denominator);
        BigInteger rhs = o.numerator.multiply(denominator);
        return lhs.compareTo(rhs);
    }
}
