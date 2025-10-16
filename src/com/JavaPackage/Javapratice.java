package com.JavaPackage;

import java.util.Scanner;  // Import Scanner class

public class Javapratice {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter your age: ");  
        int age = sc.nextInt();              

        if (age >= 18) {
            System.out.println("Eligible to vote.");
        } else {
            System.out.println("Not eligible to vote.");
        }

        sc.close();  // Close scanner
    }
}
