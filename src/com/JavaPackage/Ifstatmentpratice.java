package com.JavaPackage;

public class Ifstatmentpratice {

    public static void main(String[] args) {
        boolean fever = true;
        String condition = "No Corona";
        
        if (fever) {
            System.out.println("Positive");
        } else if (condition.equals("No Corona")) {
            System.out.println("No Corona");
        } else {
            System.out.println("Negative");
        }
    }
}
