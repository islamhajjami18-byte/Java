package a14_19_carRegistration;
import java.util.Scanner;

public class CarRegistration {
    
    public static Scanner sc = new Scanner(System.in);

    public static void main(String args[]) {

        CarRegistration p = new CarRegistration();

        System.out.println("Enter car registration:");
        String carReg = sc.nextLine();

        if (p.isValid(carReg)) {
            System.out.println("VALID");
        } else {
            System.out.println("NOT VALID");
        }

    }

    public boolean isValid(String str){

        if (str.length() != 7) {
            return false;
        } 

        for (int i = 0; i < 4; i++) {
            char c = str.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            } 
        }

        String forbiddenC = "AEIOUÑQÇ";
        for (int i = 4; i < str.length(); i++) {
           char c = Character.toLowerCase(str.charAt(i));
                if (c >= 'a' && c <= 'z') {
                for (int j = 0; j < forbiddenC.length(); j++) {
                    if (c == Character.toLowerCase(forbiddenC.charAt(j))) {
                        return false;
                    }
                }   
            } else {
                return false;
            } 
        }
        return true;
    }
}
