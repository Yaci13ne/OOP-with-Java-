import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Collections;


public class exercice1 {

public static void main(String[] args) {
	
	 ArrayList <Object> aL = new ArrayList<>();

	aL.add(9);
	aL.add("Hello");
	
	
	
         System.out.println(aL);
    
     
     
     LinkedList<Object> lL = new LinkedList<>(aL);

 

lL.addFirst(8);

System.out.println("-------- linkedlist : ------------------");
for (Object e : lL) {
    System.out.println(e);
}

if(
lL.containsAll(aL))
	System.out.println("linked list contains all the elements ");
aL.ensureCapacity(5);
aL.trimToSize();


System.out.println("**reversing...");

Collections.reverse(lL);
for (Object e : lL) {
    System.out.println(e);
}




System.out.println("**Shuffling...");
Collections.shuffle(lL);
for (Object e : lL) {
    System.out.println(e);
}


int taux=0;
System.out.println("**Comparing al to ll.");
for(Object i : aL)
{
	lL.contains(aL);
	taux++;
}
System.out.println("--taux :"+taux+"%");

List<Object> newlL = lL.subList(0, 3);


lL.removeFirst();
aL.clear();


System.out.println(aL.size());


}


	
	
}







