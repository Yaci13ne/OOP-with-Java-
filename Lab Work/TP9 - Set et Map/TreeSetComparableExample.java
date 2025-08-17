import java.util.Set;
import java.util.TreeSet;

public class TreeSetComparableExample {
	
	public static void main(String [] args)
	{
		Set<Personne> tree= new TreeSet();
		tree.add(new Personne("Amine",19));
		tree.add(new Personne("Reda",14));
		tree.add(new Personne("Ahmed",12));
		
		
		for(Personne p : tree)
		System.out.println(p.toString());

	}

}
