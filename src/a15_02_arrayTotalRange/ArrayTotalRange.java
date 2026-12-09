package a15_02_arrayTotalRange;
import java.util.Scanner;

public class ArrayTotalRange {
    public static void main (String args[]) {

        Scanner sc= new Scanner(System.in);

        int[] nums = {25, 32, 10, 27, 65, 21, 12, 33, 54};

        System.out.println("Enter the first element:");
        int first = sc.nextInt();

        System.out.println("Enter the last element:");
        int last = sc.nextInt();

        if (first < 0 || first > nums.length) {
            System.out.println("First element is out of range.");
            
        } 

        if (last < 0 || last > nums.length) {
            System.out.println("Last element is out of range.");
            
        }

        if (first >= 0 && first < nums.length && last >= 0 && last < nums.length) {

        String range = "";
        int total = 0; 
        for (int i = first; i <= last; i++) {
            if (i == last) { range += nums[i]; }
            else { range += nums[i] + ", ";}
            total += nums[i];
        }

        System.out.println("Range values: " + range);
        System.out.println("Total: " + total);

     }

    }
    
}
