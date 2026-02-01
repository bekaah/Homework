package homework;

import java.util.ArrayList;

import java.util.Arrays;

public class ArrayListEx {
    public static void main(String[] args) {

        ArrayList<String> namesOfStudents = new ArrayList<>();
        namesOfStudents.add("Alice");
        namesOfStudents.add("Ali");
        namesOfStudents.add("Dina");

        //System.out.println(namesOfStudents.det(2));
        for (int i = 0; i < namesOfStudents.size(); i++) {
            System.out.println(namesOfStudents.get(i));
        }
    }
}
