package homework;

public class Main {
    int age = 34;
    String name = "Ali";

    static void main(String[] args) {
        Main obj = new Main();
        obj.printAge(56);
        obj.name("Sam");
    }
    void name(String name) {
        System.out.println(name);
        System.out.println(this.name);
    }
    void printAge(int age) {
        System.out.println(age);
        System.out.println(this.age);
    }
}