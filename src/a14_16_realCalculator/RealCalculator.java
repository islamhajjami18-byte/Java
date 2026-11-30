package a14_16_realCalculator;
import java.util.Scanner;

public class RealCalculator {
    public static void main(String args []) {

        Scanner sc = new Scanner (System.in);

        RealCalculator r = new RealCalculator();

        System.out.println("Enter the first number:");
        double x = sc.nextDouble();

        System.out.println("Enter the second number:");
        double y = sc.nextDouble();

        System.out.printf("Add = %.4f%n", Math.round(r.add(x, y) * 10000.0) / 10000.0);

        System.out.printf("Subtract = %.4f%n", Math.round(r.subtract(x, y) * 10000.0) / 10000.0);

        System.out.printf("Multiply = %.4f%n", Math.round(r.multiply(x, y) * 10000.0) / 10000.0);

        System.out.printf("Divide = %.4f%n", Math.round(r.divide(x, y) * 10000.0) / 10000.0);

        System.out.printf("Power = %.4f%n", Math.round(r.power(x, y) * 10000.0) / 10000.0);

        System.out.println("Minimum = " + minimum(x, y));
        System.out.println("Maximum = " + maximum(x, y));

        sc.close();
    
    }

        public static double add(double x, double y) {
            return x + y;
        }

        public static double subtract(double x, double y) {
            return x - y;
        }

        public static double multiply(double x, double y) {
            return x * y;
        }

        public static double divide(double x, double y) {
            return x / y;
        }

        public static double modulo(double x, double y) {
            return x % y;
        }

        public static double power(double x, double y) {
            return Math.pow(x, y);
        }

        public static double minimum(double x, double y) {
            return Math.min(x, y);
        }

        public static double maximum(double x, double y) {
            return Math.max(x, y);
        }
}

