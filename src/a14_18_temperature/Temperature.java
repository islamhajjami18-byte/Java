package a14_18_temperature;
import java.util.Scanner;


public class Temperature {
    public static void main(String args []) {

        Scanner sc = new Scanner (System.in);
        Temperature temp = new Temperature();

        System.out.println("Enter the temperature value:");
        float userTemp = sc.nextFloat();

        sc.nextLine();
        System.out.println("Enter the source unit (C, F, K, R):");
        String unit1 = sc.nextLine();

        System.out.println("Enter the target unit (C, F, K, R):");
        String unit2 = sc.nextLine();

        float res = 0f;

        switch (unit1.toLowerCase()) {
            case ("c"):  
                if (unit2.equalsIgnoreCase("f")) {
                    res = temp.cToF(userTemp);
                } else if (unit2.equalsIgnoreCase("k")) {
                    res = temp.cToK(userTemp);
                } else if (unit2.equalsIgnoreCase("r")) {
                    res = temp.cToR(userTemp);
                }
                break;

            case ("f"):  
                if (unit2.equalsIgnoreCase("c")) {
                    res = temp.fToC(userTemp);
                } else if (unit2.equalsIgnoreCase("k")) {
                    res = temp.fToK(userTemp);
                } else if (unit2.equalsIgnoreCase("r")) {
                    res = temp.fToR(userTemp);
                }
                break;

            case ("k"):  
                if (unit2.equalsIgnoreCase("c")) {
                    res = temp.kToC(userTemp);
                } else if (unit2.equalsIgnoreCase("f")) {
                    res = temp.kToF(userTemp);
                } else if (unit2.equalsIgnoreCase("r")) {
                    res = temp.kToR(userTemp);
                }
                break;

            case ("r"):  
                if (unit2.equalsIgnoreCase("f")) {
                    res = temp.rToF(userTemp);
                } else if (unit2.equalsIgnoreCase("k")) {
                    res = temp.rToK(userTemp);
                } else if (unit2.equalsIgnoreCase("c")) {
                    res = temp.rToC(userTemp);
                }
                break;
        
            default:
                res = 0;
                break;
        }

        if (res != 0) {
                    System.out.printf("%.2f%S is %.2f%S%n", userTemp, unit1, res, unit2);
        } else {
                   System.out.println("Source and target units cannot be the same!");
 
        }
        sc.close();


    }

        public float cToF(float c) {
            return 32 + c*9/5;
        }
        public float cToK(float f) {
            return f + 273.15f;
        }
        public float cToR(float f) {
            return (f+273.15f)*9/5;
        }
        public float fToC(float f) {
            return (f-32)*5/9;
        }
        public float fToK(float f) {
            return (f+459.67f)*5/9;
        }
        public float fToR(float f) {
            return f+459.67f;
        }
        public float kToC(float f) {
            return f-273.15f;
        }
        public float kToF(float f) {
            return f*9/5-459.67f;
        }
        public float kToR(float f) {
            return f*9/5;
        }
        public float rToC(float f) {
            return (f-491.67f)*5/9;
        }
        public float rToF(float f) {
            return f-459.67f;
        }
        public float rToK(float f) {
            return f*5/9;
        }

    }

