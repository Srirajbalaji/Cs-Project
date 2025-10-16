package org.univ;

public class College extends University {
	
	void ug() {
		System.out.println("B.sc,B.com,BCA");
	}

	void pg() {
		System.out.println("M.sc,M.com,MBA,MCA");
	}
	
	public static void main(String[] args) {
		College c= new College();
		
		c.ug();
		c.pg();
	}
}
