package a15_21_sortNumbersArray;
import java.util.Scanner;

public class SortNumbersArray {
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

        public int[] sortArrayAsc(int[] array) {

        }

        public int[] sortArrayDesc(int[] array){
            
        }

    }
}
