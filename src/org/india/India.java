package org.india;

import org.andrapradesh.Andrapradesh;

public class India extends Andrapradesh {
    public void india() {
        System.out.println("Welcome to India");
    }

    public static void main(String[] args) {
        India ind = new India();

        ind.india();          
        ind.tamillanguage();  
        ind.malayalam();      
        ind.telugu();         
    }
}
