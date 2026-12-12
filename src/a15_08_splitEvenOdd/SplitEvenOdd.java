package a15_08_splitEvenOdd;
import java.lang.foreign.SymbolLookup;
import java.util.Scanner;

public class SplitEvenOdd {
    public static void main(String args []) {

        Scanner sc = new Scanner(System.in);

        int[] array = {1, 47, 11, 32, -60, 91, -34, 56, 77, 120, 240, -25, 16, 33, 145, 256};


        System.out.println("Even (enter true or false):");
        String answer = sc.nextLine();
        
        boolean isEven = false;
        if (answer.equalsIgnoreCase("true")) { 
            isEven = true;
            System.out.println("Even numbers: ["); 
        }
        else {
            System.out.println("Odd numbers: [");
        }


        public static int[] splitEvenOdd(int[] data, boolean isEven) {
            if (isEven) {

                
                for (int i = 0; i < data.length; i++) {

                }
            }
        }


    }
}
