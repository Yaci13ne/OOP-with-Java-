import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetComparatorExample2 {
    public static void main(String[] args) {
    	
    	Comparator<Personne> com = new AgeComparator();
    	
    	
        TreeSet<Personne> personnes = new TreeSet<>(com);

        personnes.add(new Personne("Amine", 25));
        personnes.add(new Personne("Réda", 30));
        personnes.add(new Personne("Ahmed", 20));

        for (Personne p : personnes) {
            System.out.println(p);
        }
    }
}
