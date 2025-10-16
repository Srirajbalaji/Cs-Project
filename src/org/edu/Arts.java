package org.edu;


public class Arts extends Education {

    public void bSc() {
        System.out.println("Bachelor of Science (B.Sc)");
    }

    public void bEd() {
        System.out.println("Bachelor of Education (B.Ed)");
    }

    public void bA() {
        System.out.println("Bachelor of Arts (B.A)");
    }

    public void bBA() {
        System.out.println("Bachelor of Business Administration (BBA)");

}
    @Override
    public void ug() {
        System.out.println("UG courses in Arts: B.Sc, B.Ed, B.A, BBA");
    }

    
    @Override
    public void pg() {
        System.out.println("PG courses in Arts: M.A, M.Sc, MBA, M.Ed");
    }

public static void main(String[] args) {
	Arts a =new Arts();
	
	  a.bSc();
      a.bEd();
      a.bA();
      a.bBA();

      // Calling overridden methods
      a.ug();
      a.pg();
  }
}





