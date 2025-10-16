package com.JavaPackage;

public class Variabletypes {
    
    // Instance variable
    String name = "Vijay";

    // Static variable
    static String role = "Software Engineer";

    // Final variable
    final short empNo = 12345;

    public static void main(String[] args) {
        // Local variable
        int age = 28;
        System.out.println("Age is: " + age);

        // Object creation
        Variabletypes types = new Variabletypes();

        // Calling methods
        types.printAge();
        types.printName();

        int sum = types.add();
        System.out.println("Sum returned to main method: " + sum);
    }

    void printAge() {
        int age = 35;  // Local variable (different from main)
        System.out.println("Age is: " + age);
        System.out.println("Name given: " + name);
        System.out.println("Role assigned: " + role);
        System.out.println("Employee No: " + empNo);
    }

    void printName() {
        System.out.println("Name given: " + name);
        System.out.println("Role assigned: " + role);
    }

    int add() {
        int number1 = 10, number2 = 30;
        int result = number1 + number2;
        System.out.println("Sum of 2 numbers: " + result);
        return result;
    }
}
