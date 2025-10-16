package org.bike;

public class Ktm  implements Bike {
	
	public void cost() {
		System.out.println("150000");
	}
	
	public void speed() {
		System.out.println("150 to 180");
	}
	
	public static void main(String[] args) {
		Ktm k = new Ktm();
		
		k.cost();
		k.speed();
	}
}
