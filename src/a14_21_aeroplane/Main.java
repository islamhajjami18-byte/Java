package a14_21_aeroplane;
import java.util.Scanner;

public class Main {

    public static Scanner sc = new Scanner(System.in);
    public static void main(String args[]) {

        System.out.println("Enter distance in Km:");
        double distance = sc.nextDouble();

        System.out.println("Enter speed in Km/h:");
        double speed = sc.nextDouble();

         Aeroplane ae = new Aeroplane();
        System.out.println("Time: " + ae.flightTime(distance, speed));

        sc.close();

    }
}
