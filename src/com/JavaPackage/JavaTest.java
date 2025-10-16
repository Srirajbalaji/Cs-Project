package com.JavaPackage;

public class JavaTest {

    String name = "Sara";  // Global (Instance) Variable

    static String role = "QA Engineering";  // Static Variable

    final short empno = 1234;  // Final Variable

    static final String Location = "Erode"; // Static Final (Constant)

    public static void main(String arg[]) {

        int age = 30;   // Local Variable
        System.out.println("Age is :" + age);

        JavaTest types = new JavaTest();

        types.printAge();

        System.out.println("Role assigned :" + role);

        types.printName();

        int sum = types.add();
        System.out.println("Sum from main method :" + sum);
    }

    void printAge() {
        int age = 35; // Local Variable
        System.out.println("Age is :" + age);
        System.out.println("Name given :" + name);
    }

    void printName() {
        System.out.println("Name given :" + name);
        System.out.println("Role assigned :" + role);
    }

    int add() {
        int number1 = 10, number2 = 30;  // Local Variables
        int result = number1 + number2;
        System.out.println("Sum of 2 numbers:" + result);
        return result;
    }
}
