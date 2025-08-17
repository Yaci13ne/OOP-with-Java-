import java.util.Comparator;
//comparator plus flexible 
// we can override compare a lot of times 

public class AgeComparator implements Comparator<Personne> {

	@Override
	public int compare(Personne o1, Personne o2) {
		return Integer.compare(o1.age, o2.age);
	}

}
