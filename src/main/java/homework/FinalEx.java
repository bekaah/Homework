package homework;

import java.util.Scanner;

public class FinalEx {

    static final String BABY1 = "Aktan";
    static final String BABY2 = "Akylai";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose your baby to be reborn:");
        System.out.println("1 - Aktan");
        System.out.println("2 - Akylai");

        int choice = sc.nextInt();

        if (choice == 1) {
            playGame(BABY1, 4, "Uwaaa");
        } else if (choice == 2) {
            playGame(BABY2, 5, "Goo Goo Ga Ga");
        } else {
            System.out.println("No baby! You cannot be reborn!");
        }
    }

    static void playGame(final String name, final int age, final String sound) {

        System.out.println("You are reborn as: " + name);
        System.out.println("Age: " + age);
        System.out.println(name + " says: " + sound);

        System.out.println("Choose what to do:");
        System.out.println("1 - Play");
        System.out.println("2 - Sleep");

        Scanner sc = new Scanner(System.in);
        int action = sc.nextInt();

        if (action == 1) {
            System.out.println(name + " is playing happily!");
        } else if (action == 2) {
            System.out.println(name + " is sleeping peacefully");
        } else {
            System.out.println(name + " is confused!");
        }
    }
}