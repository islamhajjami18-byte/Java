package a14_23_radar;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Radar radar = new Radar();

        System.out.println("Enter distance in meters:");
        int distance = sc.nextInt();
        System.out.println("Enter duration in seconds:");
        int duration = sc.nextInt();
        System.out.println("Enter Max permitted speed:");
        int maxSpeed = sc.nextInt();

        float speed = radar.speed(distance, duration);
        System.out.printf("Average speed: %.2f%n", speed);
        System.out.println("Fine: " + radar.fine(distance, duration, maxSpeed));
        System.out.println("Points: " + radar.points(distance, duration, maxSpeed));

        sc.close();
    }
}