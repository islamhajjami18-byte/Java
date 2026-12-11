package a15_05_countValuesInArray;
import java.util.Scanner;

public class CountValuesInArray {
   public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
       
        double nums[] = new double[10];

        for (int i = 0; i < nums.length; i++) {
            System.out.println("Enter number [" + i + "]:");
            double num = sc.nextDouble();
            nums[i] = num;
        }

        System.out.println("Number to search:");
        double value = sc.nextDouble();

        System.out.println(value + " appears " + countValues(nums, value) +" times");

    }

    public static int countValues(double[] array, double value) {
            int count = 0;
                for (double num : array) {
                    if (num == value) {
                        count++;
                    }

                }
            return count;

    }


}
