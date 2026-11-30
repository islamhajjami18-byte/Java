
package a14_10_triangleUtils;

import java.util.Scanner;

public class Main {

    public static final int EXIT = 0;

    public static Scanner sc = new Scanner(System.in);

    public static double round(double value) {
        return Math.round(value * 10000.0) / 10000.0;
    }

    public static void main(String args[]) {

        int Option = -1;

        while (Option != EXIT) {

            System.out.println("1. Type of triangle");
            System.out.println("2. Area");
            System.out.println("3. Perimeter");
            System.out.println("4. The three angles");
            System.out.println("0. Exit");
            System.out.println("Option?");

            Option = sc.nextInt();

            if (Option >= 1 && Option <= 4) {

                System.out.println("Enter side a:");
                double a = sc.nextDouble();

                System.out.println("Enter side b:");
                double b = sc.nextDouble();

                System.out.println("Enter side c:");
                double c = sc.nextDouble();

                if (Option == 1) {
                    System.out.println("Type: "
                            + TriangleUtils.typeOfTriangle(a, b, c));

                } else if (Option == 2) {
                    System.out.println("Area: "
                            + round(TriangleUtils.area(a, b, c)));

                } else if (Option == 3) {
                    System.out.println("Perimeter: "
                            + round(TriangleUtils.perimeter(a, b, c)));

                } else if (Option == 4) {
                    System.out.println("Angle A = "
                            + round(TriangleUtils.angleA(a, b, c)));

                    System.out.println("Angle B = "
                            + round(TriangleUtils.angleB(a, b, c)));

                    System.out.println("Angle C = "
                            + round(TriangleUtils.angleC(a, b, c)));
                }
            }
        }

        sc.close();
    }
}
