
import java.util.Scanner;
import java.util.Locale;

public class SlotMachine {

    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.UK);

    public static final int BET = 10;
    public static int moneyMachine = 1000;
    public static int moneyPlayer = 100;

    public static byte menu() {
        byte option;

        do {
            System.out.print("MENU: 1. Insert Coin / 0. Quit. Choose option: ");
            option = scanner.nextByte();
        } while (option != 0 && option != 1);

        return option;
    }

    public static byte randomFruit() {
        int random = (int) (Math.random() * 11) + 1;

        if (random <= 2) return 1;
        if (random <= 4) return 2;
        if (random <= 6) return 3;
        if (random <= 8) return 4;
        if (random <= 10) return 5;

        return 6;
    }

    public static String figure(byte val) {
        switch (val) {
            case 1: return "STRAWBERRY";
            case 2: return "BANANA";
            case 3: return "APPLE";
            case 4: return "LEMON";
            case 5: return "WATERMELON";
            case 6: return "STAR";
            default: return "NOTHING";
        }
    }

    public static boolean isTwoFruits(byte fruit1, byte fruit2, byte fruit3) {
        return (fruit1 == fruit2 && fruit1 != 6 && fruit3 != fruit1)
            || (fruit1 == fruit3 && fruit1 != 6 && fruit2 != fruit1)
            || (fruit2 == fruit3 && fruit2 != 6 && fruit1 != fruit2);
    }

    public static boolean isTwoFruitsOneStar(byte fruit1, byte fruit2, byte fruit3) {
        return (fruit1 == fruit2 && fruit1 != 6 && fruit3 == 6)
            || (fruit1 == fruit3 && fruit1 != 6 && fruit2 == 6)
            || (fruit2 == fruit3 && fruit2 != 6 && fruit1 == 6);
    }

    public static boolean isThreeFruits(byte fruit1, byte fruit2, byte fruit3) {
        return fruit1 == fruit2 && fruit2 == fruit3 && fruit1 != 6;
    }

    public static boolean isTwoStars(byte fruit1, byte fruit2, byte fruit3) {
        return (fruit1 == 6 && fruit2 == 6 && fruit3 != 6)
            || (fruit1 == 6 && fruit3 == 6 && fruit2 != 6)
            || (fruit2 == 6 && fruit3 == 6 && fruit1 != 6);
    }

    public static boolean isThreeStars(byte fruit1, byte fruit2, byte fruit3) {
        return fruit1 == 6 && fruit2 == 6 && fruit3 == 6;
    }

    public static String result(byte fruit1, byte fruit2, byte fruit3) {

        if (isThreeStars(fruit1, fruit2, fruit3))
            return "THREE STARS";

        if (isThreeFruits(fruit1, fruit2, fruit3))
            return "THREE FRUITS";

        if (isTwoStars(fruit1, fruit2, fruit3))
            return "TWO STARS";

        if (isTwoFruitsOneStar(fruit1, fruit2, fruit3))
            return "TWO FRUITS ONE STAR";

        if (isTwoFruits(fruit1, fruit2, fruit3))
            return "TWO FRUITS";

        return "NOTHING";
    }

    public static int prize(String result) {
        switch (result) {
            case "TWO FRUITS":
                return BET;

            case "TWO FRUITS ONE STAR":
                return BET * 3;

            case "TWO STARS":
                return BET * 4;

            case "THREE FRUITS":
                return BET * 5;

            case "THREE STARS":
                return BET * 11;

            default:
                return 0;
        }
    }

    public static void play(byte fruit1, byte fruit2, byte fruit3) {

        String result = result(fruit1, fruit2, fruit3);
        int prize = prize(result);

        moneyPlayer -= BET;
        moneyMachine += BET;

        if (prize > 0) {
            moneyPlayer += prize;
            moneyMachine -= prize;
        }

        System.out.println("Result: " + figure(fruit1) + " "
                + figure(fruit2) + " " + figure(fruit3));

        System.out.println(result + " -> " + prize);
        System.out.println("Money user: " + moneyPlayer);
        System.out.println("Money machine: " + moneyMachine);
    }

    public static void main(String[] args) {

        byte option = 1;

        while (option == 1 && moneyPlayer >= BET && moneyMachine >= BET * 10) {

            option = menu();

            if (option == 1) {

                byte fruit1 = randomFruit();
                byte fruit2 = randomFruit();
                byte fruit3 = randomFruit();

                play(fruit1, fruit2, fruit3);
            }
        }

        System.out.println("BYE!");
    }
}
