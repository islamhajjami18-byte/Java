package a15_17_arrayWithUniqueNumbers;
import java.util.Scanner;


public class ArrayWithUniqueNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] nums = {1, 2, 3, 4, 5, 1, 2, 3};

         int[] newArray = arrayWithUniqueNumbers(nums);
        String res = "";

                for (int i = 0; i < newArray.length; i++) {
                        if (i == newArray.length - 1) { 
                            res += newArray[i]; 
                        }
                        else { 
                            res += newArray[i] + ", "; 
                        }
                    }

            System.out.println("[" + res + "]");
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

    
    public static int[] arrayWithUniqueNumbers(int[] array) {

        int[] dif = new int[countUniqueNumbers(array)];

        int index = 0;

        for (int i = 0; i < array.length; i++) {

            boolean found = false;

            for (int j = 0; j < i; j++) {

                if (array[i] == array[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                dif[index] = array[i];
                index++;
            }
        }

        return dif;
    }

  
}
