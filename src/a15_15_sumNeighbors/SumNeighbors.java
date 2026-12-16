package a15_15_sumNeighbors;
import java.util.Scanner;

public class SumNeighbors {
    public static void main(String args[]) {

        int[] nums = {};
        
        Scanner sc = new Scanner(System.in);

        System.out.println("pos?");
        int pos = sc.nextInt();

        System.out.println(sumNeighbors(nums, pos));


    }

    
public static int sumNeighbors(int[] array, int pos) {
        
        if (array.length == 0 || pos < 0 || pos >= array.length) {
                return -1;
            }

            int sum = 0;

            if (pos == 0) {
                sum = array[pos] + array[pos + 1];

            } else if (pos == array.length - 1) {
                sum = array[pos] + array[pos - 1];

            } else {
                sum = array[pos - 1] + array[pos] + array[pos + 1];
            }

            return sum;
        }


}
