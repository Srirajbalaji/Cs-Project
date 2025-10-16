package com.JavaClass;

public class TwoDArray {
	public static void main(String[] args) {
		int [][] array = {{456},{678},{9876},{657889}};
		
		for (int row =0; row<array.length;row++) {
			for(int col= 0; col<array[row].length;col++) {
				System.out.println(array[row][col]+ " ");
			}
		}
	
	}

}
