package a15_07_joinTwoArrays;

public class JoinTwoArrays {
    public static void main(String arg[]) {

       double[] array1 = {10.5, 7.4, 20.10, 35.32, 60.67, 9.21, 3.4, 53.6, 17.3, 87.8};
       double[] array2 = {12.6, 4.7, 1.31, 32.54, 60.4, 9.31, 134.0, 55.2, 12.2, 43.6, 3.6};

       double[] newArray = join(array1, array2);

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

       public static double[] join(double[] a, double[] b) {
            
            int count = a.length + b.length;
            double[] newArray = new double[count];

            for (int i = 0; i < a.length; i++) {
                newArray[i] = a[i];
            }

            int index = 0;
            for (int j = a.length; j < count; j++) {
                newArray[j] = b[index++];
            }
            return newArray;
        }

    }
