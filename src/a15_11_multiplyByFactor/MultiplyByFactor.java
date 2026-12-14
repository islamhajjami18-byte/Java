package a15_11_multiplyByFactor;
import java.util.Scanner;

public class MultiplyByFactor {

    
    public static void main (String args[]) {

        int[] nums = {21, 33, 45, 3, 12, -6, 12, 153, 211, 223, 15, 22, 43, -3, -6, 15};

        MultiplyByFactor m = new MultiplyByFactor();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter factor:");
        int factor = sc.nextInt();
        
        int[] newArray = m.multiplyByFactor(nums, factor);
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
    

    public int[] multiplyByFactor(int[] array, int factor) {

        int[] newArray = array.clone();

        for (int i = 0; i < newArray.length; i++){

            newArray[i] *= factor;
        }

        return newArray;
    }


}
