package a15_01_arrayTotal;

public class ArrayTotal {
    public static void main(String args[]) {

        int[] numbers = {5, 8, 12, 20, 7, 15, 32, 125, 555};

        int total = 0;
        String values = "";
        for (int i = 0; i < numbers.length; i++) {
           if (i == numbers.length - 1) {
               values += numbers[i];
           } else {
               values += numbers[i] + ", " ;
           }
            total += numbers[i];

        }

        System.out.println("Array values: " + values);
        System.out.println("Total: " + total);

    }
}
