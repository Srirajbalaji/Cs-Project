package com.JavaPackage;

public class Countevennumbers {
    public static void main(String[] args) {
        
        int count = 0;
        
        for (int i = 2; i <= 100; i += 2) {   // Even numbers only
            count++;
        }
        
        System.out.println("Count of even numbers from 1 to 100 = " + count);
    }
}
