package a15_03_arrayStatistics;
import java.util.Scanner;

public class ArrayStatistics {
   public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of items (greater than 0):");
        int items = sc.nextInt();

        while (items <= 0) {
            System.out.println("Enter number of items (greater than 0):");
            items = sc.nextInt();
        }

        double nums[] = new double[items];

        for (int i = 0; i < nums.length; i++) {
            System.out.println("Enter number [" + i + "]:");
            double num = sc.nextDouble();
            nums[i] = num;
        }

        System.out.println("Sum array = " + sumArray(nums));
        System.out.println("Mean value = " + meanArray(nums));
        System.out.println("Max value = " + maxValueArray(nums));
        System.out.println("Min value = " + minValueArray(nums));

    }

        public static double sumArray(double[] x) {
            double total = 0;
            for (double num : x) {
                total += num;
            }
            return total;
        }

        public static double meanArray(double[] x) {
            return sumArray(x) / x.length;
        }

        public static double maxValueArray(double[] x) {
            double max = 0;
            for(double num : x) {
                if (num > max) {
                    max = num;
                }
            }
            return max;
        }

        public static double minValueArray(double[] x) {
            double min = x[0];
            for(double num : x) {
                if (num < min) {
                    min = num;
                }
            }
            return min;
        }




   } 

