package a15_08_splitEvenOdd;
import java.util.Scanner;

public class SplitEvenOdd {
    public static void main(String args []) {

        Scanner sc = new Scanner(System.in);

        int[] array = {1, 47, 11, 32, -60, 91, -34, 56, 77, 120, 240, -25, 16, 33, 145, 256};


        System.out.println("Even? (enter true or false):");
        String answer = sc.nextLine();
        
        String res = "";

        if (answer.equalsIgnoreCase("true")) { 
            
            int[] newArray = splitEvenOdd(array, true);

                for (int i = 0; i < newArray.length; i++) {
                        if (i == newArray.length - 1) { 
                            res += newArray[i]; 
                        }
                        else { 
                            res += newArray[i] + ", "; 
                        }
                    }

        System.out.println("Even numbers: [" + res + "]");

        }
        else {
            int[] newArray = splitEvenOdd(array, false);
            
                for (int i = 0; i < newArray.length; i++) {
                        if (i == newArray.length - 1) { 
                            res += newArray[i]; 
                        }
                        else { 
                            res += newArray[i] + ", "; 
                        }
                    }

            System.out.println("Odd numbers: [" + res + "]");

        }

    }
        
            public static int[] splitEvenOdd(int[] data, boolean isEven) {

                int evenCount = 0;
                int oddCount = 0;

                for (int num : data) {
                    if (num % 2 == 0) {
                        evenCount++;
                    } else {
                        oddCount++;
                    }
                }

                if (isEven) {
                    int[] evenNum = new int[evenCount];
                    int index = 0;

                    for (int i = 0; i < data.length; i++) {
                        if (data[i] % 2 == 0) {
                            evenNum[index] = data[i];
                            index++;
                        }
                    }

                    return evenNum;

                } else {
                    int[] oddNum = new int[oddCount];
                    int index = 0;

                    for (int i = 0; i < data.length; i++) {
                        if (data[i] % 2 != 0) {
                            oddNum[index] = data[i];
                            index++;
                        }
                    }

                    return oddNum;
                }
            }

 }

