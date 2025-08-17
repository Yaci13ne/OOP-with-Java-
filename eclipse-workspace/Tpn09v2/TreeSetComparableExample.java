import java.util.TreeSet;

public class TreeSetComparableExample {

	public static void main(String[] args) {
TreeSet <Personne> trs = new TreeSet<>();
		
	Personne p1 = new Personne ("Amine ",17);
		
	Personne p2 = new Personne ("Reda ",13);
	Personne p3 = new Personne ("Ahmed ",16);
	
	trs.add(p1);
	trs.add(p2);
	trs.add(p3);

	   for (Personne p : trs) {
           System.out.println(p.toString()); 
       }
	   
	   System.out.println("--------------part 2--------");

	   TreeSet <Personne> trs2 = new TreeSet<>(new AgeComparator() );
	   Personne p11 = new Personne ("Amine ",17);
		
		Personne p22 = new Personne ("Reda ",13);
		Personne p33 = new Personne ("Ahmed ",16);
		
		trs2.add(p11);
		trs2.add(p22);
		trs2.add(p33);

		
		   for (Personne p : trs2) {
	           System.out.println(p.toString()); 
	       }

		
	}

}
