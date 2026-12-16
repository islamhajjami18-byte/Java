package a15_16_countUniqueNumbers;
import java.util.Scanner;


public class CountUniqueNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] nums = {1, 3, 5, 12, 25, 44, -3, 0, 3, 6, 4, 3, 22, 3, 5, 7};

        System.out.println(countUniqueNumbers(nums));

    }

    
public static int countUniqueNumbers(int[] array) {

    int dif = 0;

    for (int i = 0; i < array.length; i++) {

        boolean found = false;

        for (int j = 0; j < i; j++) {

            if (array[i] == array[j]) {
                found = true;
                break;
            }
        }

        if (!found) {
            dif++;
        }
    }

    return dif;
}


}
