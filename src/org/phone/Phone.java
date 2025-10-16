package org.phone;

import org.phoneInfo.phoneInfo;

public class Phone {
   

    // Constructor
    public Phone() {
        System.out.println("Phone Information");
        System.out.println("------------------");
    }

    // Overloaded methods
    private void phoneInfo(String name) {
        System.out.println("Mobile name: " + name);
    }

    private void phoneInfo(int model, String brand) {
        System.out.println("Model: " + model);
        System.out.println("Brand: " + brand);
    }

    private void phoneInfo(int storage, String version, long ram) {
        System.out.println("Storage: " + storage + "GB");
        System.out.println("Version: " + version);
        System.out.println("RAM: " + ram + "GB");
    }

    public static void main(String[] args) {
        // Object creation
    	phoneInfo p = new phoneInfo();

        // Calling overloaded methods
        p.phoneInfo("iPhone");
        p.phoneInfo(13, "Apple");
        p.phoneInfo(256, "iOS 17", 8);
    }
}
