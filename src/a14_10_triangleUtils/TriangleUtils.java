package a14_10_triangleUtils;

public class TriangleUtils {

    public static final String EQUILATERAL = "Equilateral";
    public static final String ISOSCELES = "Isosceles";
    public static final String SCALENE = "Scalene";
    public static final String ERROR = "Error";

    public static boolean isTriangle(double a, double b, double c) {
        if ((a + b) > c && (a + c) > b && (b + c) > a) {
            return true;
        }
        return false;
    }

    public static String typeOfTriangle(double a, double b, double c) {

        if (!isTriangle(a, b, c)) {
            return ERROR;
        }

        if (a == b && b == c) {
            return EQUILATERAL;
        } else if (a == b || a == c || b == c) {
            return ISOSCELES;
        } else {
            return SCALENE;
        }
    }

    public static double area(double a, double b, double c) {

        if (!isTriangle(a, b, c)) {
            return -1;
        }

        double areaTriangle = 0;

        if (a == b && b == c) {
            areaTriangle = Math.sqrt(3) * Math.pow(a, 2) / 4;

        } else if (a == b || a == c || b == c) {

            if (a == b) {
                areaTriangle = c * Math.sqrt(
                        Math.pow(a, 2) - Math.pow(c, 2) / 4) / 2;

            } else if (a == c) {
                areaTriangle = b * Math.sqrt(
                        Math.pow(a, 2) - Math.pow(b, 2) / 4) / 2;

            } else {
                areaTriangle = a * Math.sqrt(
                        Math.pow(b, 2) - Math.pow(a, 2) / 4) / 2;
            }

        } else {
            double s = (a + b + c) / 2;
            areaTriangle = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        return areaTriangle;
    }

    public static double perimeter(double a, double b, double c) {
        double p = a + b + c;
        return p;
    }

    public static double angleA(double a, double b, double c) {
        double angleA = Math.toDegrees(Math.acos(
                (Math.pow(b, 2) + Math.pow(c, 2) - Math.pow(a, 2))
                / (2 * b * c)));

        return angleA;
    }

    public static double angleB(double a, double b, double c) {
        double angleB = Math.toDegrees(Math.acos(
                (Math.pow(a, 2) + Math.pow(c, 2) - Math.pow(b, 2))
                / (2 * a * c)));

        return angleB;
    }

    public static double angleC(double a, double b, double c) {
        double angleC = Math.toDegrees(Math.acos(
                (Math.pow(a, 2) + Math.pow(b, 2) - Math.pow(c, 2))
                / (2 * a * b)));

        return angleC;
    }
}