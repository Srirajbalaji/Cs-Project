package com.JavaClass;

public class TwoLiteralAndNonLiteral {
	
	public static void main(String[] args) {
		
		//Literal:
		String s1 = "Nisha";
		String s2 = "Nisha";

		System.out.println("1.1Literal:");
		System.out.println("--------");
		
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));
		
		//Non-Literal:
		String s3 = new String ("Nisha");
		String s4 = new String ("Nisha");
		
		System.out.println("Non-Literal:");
		System.out.println("------------");
		
		System.out.println(System.identityHashCode(3));
		System.out.println(System.identityHashCode(s4));
		
		//Non-Literal:
		String b1 = new String(" Nisha");
		String b2 = new String("Rengan");
		String b3 = new String ("NishaRengan");
		
		System.out.println("1.2Non-Literal:");
		System.out.println("------------");
		
		System.out.println(System.identityHashCode(b1));
		System.out.println(System.identityHashCode(b2));
		System.out.println(System.identityHashCode(b3));
		
		
		//Non-Literal:
				String c1 =  "Nisha";
				String c2 =	 "Rengan";
				String c3 =  "NishaRengan";
				
				System.out.println("1.3Literal:");
				System.out.println("------------");
				
				System.out.println(System.identityHashCode(c1));
				System.out.println(System.identityHashCode(c2));
				System.out.println(System.identityHashCode(c3));
	}
}