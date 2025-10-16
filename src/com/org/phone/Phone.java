package com.org.phone;

public class Phone {
    
    // Constructor
    public Phone() {
        System.out.println("Phone");
        System.out.println("------");
    }
    
    private void phoneInfo(String model) {
        System.out.println("Model: " + model);
    }
    
    private void phoneInfo(String model, int price) {
        System.out.println("Model: " + model + ", Price: " + price);
    }
    
    private void phoneInfo(String brand, String model, double screensize) {
        System.out.println("Brand: " + brand + ", Model: " + model + ", Screen Size: " + screensize);
    }

    public static void main(String[] args) {
        Phone phn = new Phone(); // Calls constructor

        phn.phoneInfo("iPhone 13");
        phn.phoneInfo("iPhone 13", 60000);
        phn.phoneInfo("OnePlus", "13R", 6.3);
    }
}
