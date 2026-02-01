package homework;

import java.util.ArrayList;
import java.util.Scanner;

public class ListStringEx {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> products = new ArrayList<>();

        products.add("iPhone");
        products.add("iPad");
        products.add("iMac");
        products.add("MacBook");
        products.add("Apple Watch");

        System.out.println("Welcome to Apple Store");
        System.out.println("Our products:");

        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + " - " + products.get(i));
        }

        System.out.println("Choose a product number to buy:");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= products.size()) {
            String selectedProduct = products.get(choice - 1);
            System.out.println("You bought: " + selectedProduct);
        } else {
            System.out.println("Invalid choice!");
        }

    }
}
