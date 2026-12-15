package a15_12_searchTextInArray;
import java.util.Scanner;

public class SearchTextInArray {
    public static void main(String agrs[]) {

        Scanner sc = new Scanner(System.in);
        SearchTextInArray s = new SearchTextInArray();

        String[] pelis = {"Spirited Away", "My Neighbor Totoro", "Princess Mononoke", "Howl's Moving Castle", "Your Name", "A Silent Voice", "Akira", "Ghost in the Shell", "Weathering With You", "The Girl Who Leapt Through Time", "Paprika", "The Garden of Words", "My Hero Academia", "Castle in the Sky"};

        System.out.println("1. Find first position");
        System.out.println("2. Find all positions");
        System.out.println("3. Find all elements");

        System.out.println("Option:");
        int op = sc.nextInt();

        while (op < 1 || op > 3) { 
            System.out.println("Option:");
             op = sc.nextInt();
        }
        
        sc.nextLine();
        System.out.println("Enter text to find:");
        String txt = sc.nextLine();
        String textLow = txt.toLowerCase();
        
        
        if (op == 1) {
            System.out.println(s.findFirstPosition(pelis, textLow));
        } else if (op == 2) {
            int[] newArray = s.findAllPositions(pelis, textLow);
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
        } else {
            String[] newArray = s.findAllElements(pelis, textLow);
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
    public int findFirstPosition(String[] array, String text) {

        int firstPos = 0; 

        for (int i = 0; i < array.length; i++) {
            if(array[i].toLowerCase().contains(text)) {
                firstPos = i;
                return firstPos;
            }
        }
        return -1;
    }
    public int[] findAllPositions(String[] array, String text) {

        int count = 0; 
        for (int i = 0; i < array.length; i++) {
            if(array[i].toLowerCase().contains(text)) {
                count++;
            }
        }
        int[] allPos = new int[count];
        
        int index = 0; 
        for (int i = 0; i < array.length; i++) {
            if(array[i].toLowerCase().contains(text)) {
                allPos[index] = i;
                index++;
            }
        }

        return allPos;
        

    }
    public String[] findAllElements(String[] array, String text) {
        int count = 0; 
        for (int i = 0; i < array.length; i++) {
            if(array[i].toLowerCase().contains(text)) {
                count++;
            }
        }
        String[] allElements = new String[count];
        
        int index = 0; 
        for (int i = 0; i < array.length; i++) {
            if(array[i].toLowerCase().contains(text)) {
                allElements[index] = array[i];
                index++;
            }
        }

        return allElements;

    }



}
