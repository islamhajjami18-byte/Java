package array;

public class Array1 {

    public static void main(String args[]) {
        double[] nums = new double[10];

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
    }
    
}
