package homework;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Lab2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String answer = "yes";

        while (answer.equalsIgnoreCase("yes")) {
            System.out.print("Enter student name: ");
            String studentName = sc.nextLine();

            System.out.print("Enter number of subjects: ");
            int amount = sc.nextInt();
            sc.nextLine();

            ArrayList<String> subjects = new ArrayList<>();
            ArrayList<Integer> grades = new ArrayList<>();

            for (int i = 1; i <= amount; i++) {

                System.out.print("Enter subject " + i + ": ");
                subjects.add(sc.nextLine());
            }

            for (int i = 0; i < amount; i++) {
                int randomGrade = rand.nextInt(5) + 1;
                grades.add(randomGrade);
            }

            double sum = 0;
            for (int grade : grades) {
                sum += grade;
            }

            double gpa = sum / amount;

            System.out.println("Student: " + studentName);
            System.out.println("Subjects and Grades:");

            for (int i = 0; i < subjects.size(); i++) {
                System.out.println(subjects.get(i) + " - " + grades.get(i));
            }

            System.out.println("Total GPA: " + gpa);
            System.out.print("Do you want to add another student? (yes/no): ");
            answer = sc.nextLine();
        }


    }
}