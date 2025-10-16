package com.JavaClass;

public class Fruits {
	
	public static void main(String[] args) {
		String[] Fruits = {"Apple", "Banana", "Mango", "Orange", "Grapes"};
	
        // Literal Array:
	    for (int i = 0; i < Fruits.length; i++) {
		    System.out.println("Fruits: " + Fruits[i]);
	    }
		
        // Enhanced for loop:
        for (String name : Fruits) {
    	    System.out.println("Enhanced for loop: " + name);
        }
        
        //Reverse loop:
        for (int i =(Fruits.length-1); i>=0; i--){
        	System.out.println("name:"  +  Fruits[i]);
        }
	}
}
