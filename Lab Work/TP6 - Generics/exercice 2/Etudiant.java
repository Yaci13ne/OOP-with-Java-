package tp6;

import java.util.ArrayList;
import java.util.List;

public class Etudiant {
	String nom;
	Etudiant(String nom)
	{
		
		this.nom= nom;
	}
	
	
	public static <T> List findAllOccurences (List<T> List ,T cible ) {
		List<Integer> l = new ArrayList<>();
		int i=0;
		for(T e : List)
		{if(e.equals(cible))
			l.add(i);
			
		i++;
			
		}
		
		if(i==0 || l.isEmpty()) return null;
		
		return l;
		
	}


	@Override
	public String toString() {
		return "Etudiant [nom=" + nom + "]";
	}

}
