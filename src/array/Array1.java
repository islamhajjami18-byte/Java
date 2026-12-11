package array;

public class Array1 {

    public static void main(String args[]) {
/*         double[] nums = new double[10];

        for (int i = 0; i < nums.length; i++) {

            nums[i]= i * 2;
            System.out.println(nums[i]= i * 2);
        }

        char[] c = {'a', 'b', 'c', ' ', 'g', '.'};

        String txt = "";

        for (int i = c.length - 1; i >= 0; i--) {
            txt += c[i];
        }
        
        System.out.println(txt);
    */
    
        double[] a1 = {4.5, -6.2, 7.4, 8.2,-2.3};
        double[] a2 = {4.5, 0, 7.4, 8.2,0};
        double[] a3 = {4.5, 7.4, 8.2};
    
        int count = 0; 

        for (double num : a1) {
            if (num > 0) {
                count++;
            }
        }

        double[] newArray = new double[count];

        int index = 0;
        for (double i = 0; i < a1.length; i++) {
                if (a1[i] > 0) {
                    newArray[index] = a[i];
                    index++;
                }
            }

        }
    
    
    }
