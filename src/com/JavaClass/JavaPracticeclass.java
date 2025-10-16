package com.JavaClass;

public class JavaPracticeclass {
	
    public static void main(String[] args) {
        String[] stdNames = {"Siva","Sridhar","Balaji"};
	
        /// Literal Array (using index loop)
        for (int i = 0; i < stdNames.length; i++) {
            System.out.println("std name: " + stdNames[i]);
        }
	
        /// Enhanced for loop
        for (String name : stdNames) {
            System.out.println("Enhanced for loop: " + name);
        }
    ///Reversal array:
    for (int i =(stdNames.length-1);i>=0;i--){
    	
    	System.out.println("Name:"  +stdNames[i]);
    }
    }
    
}
