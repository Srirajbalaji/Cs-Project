package com.org.emp;

public class Employee {
	    private void Employee() {
        System.out.println("\nEmployee ID's");
        System.out.println("-------------");
    }

    // Method with int argument
    private void empId(int id) {
        System.out.println("Employee ID (int): " + id);
    }

    // Method with String argument
    private void empId(String id) {
        System.out.println("Employee ID (String): " + id);
    }

    // Method with double argument
    private void empId(double id) {
        System.out.println("Employee ID (double): " + id);
    }

    // Method with long argument
    private void empId(long id) {
        System.out.println("Employee ID (long): " + id);
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        
        // Print header
        emp.Employee();
        
        // Calling overloaded methods
        emp.empId(101);          
        emp.empId("E102");       // String
        emp.empId(103.45);       // double
        emp.empId(123456789L);   // long
    }
}
