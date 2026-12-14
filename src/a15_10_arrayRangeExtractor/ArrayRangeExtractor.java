package a15_10_arrayRangeExtractor;
import java.util.Scanner;

public class ArrayRangeExtractor {
    public static void main (String args[]) {

        ArrayRangeExtractor A = new ArrayRangeExtractor();
        Scanner sc = new Scanner(System.in);

        String[] marvel = {"Iron Man", "Captain America", "Hulk", "Spider-Man", "Thor", "Black Widow", "Wolverine" , "Deadpool", "Doctor Strange", "Black Panther"};

        System.out.println("Enter from:");
        int first = sc.nextInt();

        System.out.println("Enter to:");
        int second = sc.nextInt();

        String[] newArray = A.extractRange(marvel, first, second);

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

    
public String[] extractRange(String[] array, int from, int to) {

    if (from > to) {
        int temp = from;
        from = to;
        to = temp;
    }

    if ((from < 0 && to < 0) ||
        (from >= array.length && to >= array.length)) {
        return new String[] {};
    }

    if (from < 0) {
        from = 0;
    }

    if (to >= array.length) {
        to = array.length - 1;
    }

    String[] newArray = new String[(to - from) + 1];

    int index = 0;

    for (int i = from; i <= to; i++) {
        newArray[index] = array[i];
        index++;
    }

    return newArray;
    }


}
