package a14_33_slotMachine;

import java.util.Locale;
import java.util.Scanner;

public class SlotMachine {

    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.UK);

    public static final int BET = 10;
    public static final byte STAR = 6;
    public static int moneyMachine = 1000;
    public static int moneyPlayer = 100;

    public static final String MENU_TEXT = "MENU: 1. Insert Coin / 0. Quit. Choose option:";
    public static final String RESULT_TEXT = "Result: ";
    public static final String MONEY_USER_TEXT = "Money user: ";
    public static final String MONEY_MACHINE_TEXT = "Money machine: ";
    public static final String BYE_TEXT = "BYE!";

    public static final String TWO_FRUITS = "TWO FRUITS";
    public static final String THREE_FRUITS = "THREE FRUITS";
    public static final String TWO_FRUITS_ONE_STAR = "TWO FRUITS ONE STAR";
    public static final String TWO_STARS = "TWO STARS";
    public static final String THREE_STARS = "THREE STARS";
    public static final String NOTHING = "NOTHING";

    public static byte menu() {
        byte option = scanner.nextByte();;
        while (option < 0 || option > 1) {
            System.out.println(MENU_TEXT);
            option = scanner.nextByte();
        }
        return option;
    }

    public static byte randomFruit() {
        
        int n = (int) (Math.random() * 11) + 1;
        if (n == 11) {
            return STAR;
        }
        return (byte) ((n + 1) / 2);
    }

    public static String figure(byte val) {
        switch (val) {
            case 1: return "STRAWBERRY";
            case 2: return "BANANA";
            case 3: return "APPLE";
            case 4: return "LEMON";
            case 5: return "WATERMELON";
            case 6: return "STAR";
            default: return "";
        }
    }

    public static boolean isTwoFruits(byte fruit1, byte fruit2, byte fruit3) {
        if (fruit1 == fruit2 && fruit1 != fruit3) {
            return fruit1 != STAR && fruit3 != STAR;
        }
        if (fruit1 == fruit3 && fruit1 != fruit2) {
            return fruit1 != STAR && fruit2 != STAR;
        }
        if (fruit2 == fruit3 && fruit2 != fruit1) {
            return fruit2 != STAR && fruit1 != STAR;
        }
        return false;
    }

    public static boolean isTwoFruitsOneStar(byte fruit1, byte fruit2, byte fruit3) {
        if (fruit1 == fruit2 && fruit3 == STAR) {
            return fruit1 != STAR;
        }
        if (fruit1 == fruit3 && fruit2 == STAR) {
            return fruit1 != STAR;
        }
        if (fruit2 == fruit3 && fruit1 == STAR) {
            return fruit2 != STAR;
        }
        return false;
    }

    public static boolean isThreeFruits(byte fruit1, byte fruit2, byte fruit3) {
        return fruit1 == fruit2 && fruit2 == fruit3 && fruit1 != STAR;
    }

    public static boolean isTwoStars(byte fruit1, byte fruit2, byte fruit3) {
        int stars = 0;
        if (fruit1 == STAR) stars++;
        if (fruit2 == STAR) stars++;
        if (fruit3 == STAR) stars++;
        return stars == 2;
    }

    public static boolean isThreeStars(byte fruit1, byte fruit2, byte fruit3) {
        return fruit1 == STAR && fruit2 == STAR && fruit3 == STAR;
    }

    public static String result(byte fruit1, byte fruit2, byte fruit3) {
        if (isThreeStars(fruit1, fruit2, fruit3)) return THREE_STARS;
        if (isThreeFruits(fruit1, fruit2, fruit3)) return THREE_FRUITS;
        if (isTwoFruitsOneStar(fruit1, fruit2, fruit3)) return TWO_FRUITS_ONE_STAR;
        if (isTwoStars(fruit1, fruit2, fruit3)) return TWO_STARS;
        if (isTwoFruits(fruit1, fruit2, fruit3)) return TWO_FRUITS;
        return NOTHING;
    }

    public static int prize(String result) {
        switch (result) {
            case TWO_FRUITS: return BET;
            case TWO_FRUITS_ONE_STAR: return BET * 3;
            case TWO_STARS: return BET * 4;
            case THREE_FRUITS: return BET * 5;
            case THREE_STARS: return BET * 11;
            default: return 0;
        }
    }

 // Must be static to be callable from main
    public static void play(byte fruit1, byte fruit2, byte fruit3) {
        String result = result(fruit1, fruit2, fruit3);
        int prize = prize(result);

        moneyPlayer = moneyPlayer - BET + prize;
        moneyMachine = moneyMachine + BET - prize;

        System.out.println(result + " -> " + prize);
        System.out.println(MONEY_USER_TEXT + moneyPlayer);
        System.out.println(MONEY_MACHINE_TEXT + moneyMachine);
    }

    public static boolean canPlay() {
        
        return moneyPlayer >= BET && moneyMachine >= BET * 11;
    }

    public static void main(String[] args) {
        while (canPlay() && menu() == 1) {
            byte f1 = randomFruit();
            byte f2 = randomFruit();
            byte f3 = randomFruit();
            System.out.println(RESULT_TEXT + figure(f1) + " " + figure(f2) + " " + figure(f3));
            play(f1, f2, f3);
        }
        System.out.println(BYE_TEXT);
    }
}