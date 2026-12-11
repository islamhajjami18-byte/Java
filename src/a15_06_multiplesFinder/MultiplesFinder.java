package a15_06_multiplesFinder;
import java.util.Scanner;

public class MultiplesFinder {
   public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of items (greater than 0):");
        int items = sc.nextInt();

        while (items <= 0) {
            System.out.println("Enter number of items (greater than 0):");
            items = sc.nextInt();
        }

        int nums[] = new int[items];

        for (int i = 0; i < nums.length; i++) {
            System.out.println("Enter number [" + i + "]:");
            int num = sc.nextInt();
            nums[i] = num;
        }

        System.out.println("Enter the number to find multiples of:");
        int multiple = sc.nextInt();

       int[] newArray = multiplesFinder(nums, multiple);

       String res = "";

       for (int i = 0; i < newArray.length; i++) {
            if (i == newArray.length - 1) { res += newArray[i]; }
            else { res += newArray[i] + ", ";}
       }

       System.out.println("[" + res + "]");
    }

    public static int[] multiplesFinder(int[] array, int multiple) {

        int count = 0; 
        for (int num : array) {
            if (num % multiple == 0) {
                count++;
            }
        }

        int[] newArray = new int[count];

        int index = 0; 
        for (int i = 0; i < array.length; i++) {
            if (array[i] % multiple == 0) {
                newArray[index] = array[i];
                index++;
            }
        }
        return newArray;
    }

}
