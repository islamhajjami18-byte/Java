package a15_13_searchNumberInArray;
import java.util.Scanner;

public class SearchNumberInArray {
    public static void main(String agrs[]) {

        Scanner sc = new Scanner(System.in);
        SearchNumberInArray s = new SearchNumberInArray();

        int[] arrayNum = {1, 3, 5, 12, 25, 44, -3, 0, 3, 6, 4, 3, 22, 3, 5, 7};

        System.out.println("1. Find first position");
        System.out.println("2. Find all positions");

        System.out.println("Option:");
        int op = sc.nextInt();

        while (op < 1 || op > 2) { 
            System.out.println("Option:");
             op = sc.nextInt();
        }
        
        System.out.println("Enter number to find:");
        int num = sc.nextInt();
        
        
        if (op == 1) {
            System.out.println(s.findFirstPosition(arrayNum, num));
        } else {
            int[] newArray = s.findAllPositions(arrayNum, num);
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
    
    }
    public int findFirstPosition(int[] array, int number) {

        int firstPos = 0; 

        for (int i = 0; i < array.length; i++) {
            if(array[i] == number) {
                firstPos = i;
                return firstPos;
            }
        }
        return -1;
    }
    public int[] findAllPositions(int[] array, int number) {

        int count = 0; 
        for (int i = 0; i < array.length; i++) {
            if(array[i] == number) {
                count++;
            }
        }
        int[] allPos = new int[count];
        
        int index = 0; 
        for (int i = 0; i < array.length; i++) {
            if(array[i] == number) {
                allPos[index] = i;
                index++;
            }
        }

        return allPos;
    
    }
    

}
