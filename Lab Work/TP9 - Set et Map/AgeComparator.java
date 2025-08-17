import java.util.Comparator;

public class AgeComparator implements Comparator<Personne> {

	@Override
	public int compare(Personne o1, Personne o2) {

		if(o1.age>o2.age) return 1;
		else return -1;
		
		
	}
	

}
