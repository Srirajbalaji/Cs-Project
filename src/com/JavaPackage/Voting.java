package com.JavaPackage;

import java.util.Scanner;  // Import Scanner class

public class Voting {

    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);   // Create Scanner object
        System.out.print("Enter your age: ");  
        int age = s.nextInt();               // Take input

        if (age >= 18) {
            System.out.println("Eligible to vote.");
        } else {
            System.out.println("Not eligible to vote.");
        }
    }
}
