package com.org.company;

public class CompanyInfo {

    // Constructor
    public CompanyInfo() {
        System.out.println("Company Information");
        System.out.println("--------------------");
    }

    // Overloaded private methods
    private void companyName(String name) {
        System.out.println("Company Name: " + name);
    }

    private void companyName(String name, String location) {
        System.out.println("Company Name: " + name + ", Location: " + location);
    }

    private void companyName(String name, String location, int id) {
        System.out.println("Company Name: " + name + ", Location: " + location + ", Employee ID: " + id);
    }

    public static void main(String[] args) {
        CompanyInfo comp = new CompanyInfo();  // constructor runs

        // call overloaded private methods (allowed since inside same class)
        comp.companyName("TCS");
        comp.companyName("EY", "Bangalore");
        comp.companyName("NTT Data", "Chennai", 101);
    }
}
