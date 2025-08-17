package c;
import a.*;
import b.*;

import java.util.ArrayList;
import java.util.Iterator;

public class PP {

	public static void main(String[] args) {

		ArrayList<I> aL = new ArrayList<>();
        aL.add(new B(10));
        aL.add(new C());
        aL.add(new B(25));
        aL.add(new C());
        
        for(I i : aL)
        {
        	if(i instanceof B) {
        		
        	i.afficher();
        	}
        	
        }
   System.out.println("dfcv");
   Iterator<I> it = aL.iterator();
   while (it.hasNext()) {
       I next = it.next();
       next.toString();
   }
   
   
	}

	
	
	
}
