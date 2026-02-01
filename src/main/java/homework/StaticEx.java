package homework;

import java.util.Scanner;

public class StaticEx {
    static int age;
    String baby;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Win baby: 1 Aktan, 2 Akylai");
        int choose = sc.nextInt();

        switch (choose) {
            case 1:
                babyAktan();
                break;
            case 2:
                babyAkylai();
                break;
            default:
                System.out.println("Bad baby No baby!");
        }
    }
    static void babyAktan() {
        String baby = "Aktan";
        int age = 4;

        System.out.println("His name is " + baby);
        System.out.println("Her age is " + age);
        System.out.println("Aktan: Uwaaa");
    }
    static void babyAkylai() {
        String baby = "Akylai";
        int age = 5;

        System.out.println("Her name is " + baby);
        System.out.println("Her age is " + age);
        System.out.println("Akylai: Goo Goo Ga Ga");
    }
}
