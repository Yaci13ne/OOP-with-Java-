package c;
import a.*;
import b.*;
import java.util.ArrayList;
import java.util.Iterator;


public class PP {
	
	
	static ArrayList<Object> aL=  new ArrayList<Object>();
	static int somme(ArrayList<Object> aL) {
		int sum = 0;
		for (Object obj : aL) {
			if (obj instanceof B) {
				sum+= ((B) obj).getA();
			}
	    }
		return sum;
	}
	    	

	public static void main(String[] args) {
	
		aL.add((Object)new B(5));
		aL.add((Object)new A(2));

	
		for (Object obj : aL) {
			if (obj instanceof B) {
				((B) obj).afficher();
			}
		}  
   
		int TheSum = somme(aL);
		System.out.println("the somme is :"+TheSum);
		
	
		 Iterator<Object> it = aL.iterator();

	        while (it.hasNext()) { 
	            B obj = (B) it.next(); 
	            obj.afficher();
	        }
	    }
    }

	


