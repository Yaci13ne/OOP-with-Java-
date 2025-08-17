import java.util.HashSet;
import java.util.LinkedHashSet;

public class main {

	public static void main(String[] args) {
		
		 System.out.println("------------------exo1------");

		Person p1 = new Person("Ali",18);
		Person p2 = new Person("Ali",18);
		Person p3 = new Person("Ali",18);
		Person p4 = new Person("Ali",18);

		HashSet <Person> hs = new HashSet<>();
		hs.add(p1);
		hs.add(p2);
		hs.add(p3);
		hs.add(p4);
		
		
p1.equals(p4);
	System.out.println("is p1 equal p4: "+p1.equals(p4));
	System.out.println("hashcode of p1 : "+p1.hashCode());
    System.out.println("HashSet"+hs);  
  //before redifinition it compares adresses and after it compares values 
	
	
    
  HashSet <Object> st = new HashSet<>();
 st.add(true);
 st.add(1);
 st.add(2);
 st.add(3);
 st.add("chaine");
 System.out.println("------------------exo 2------");
 System.out.println(st);
st.add(1);
st.add("chaine");
System.out.println("after adding repeatition");

System.out.println(st);
 
LinkedHashSet <Object> st2 = new LinkedHashSet<>();
	//treeSet works only if u add the same type 
//LinkedHashSet give you true->1->2->3->chaine.


		
	}

}
