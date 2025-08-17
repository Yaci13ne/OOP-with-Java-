package tp6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class occ {

	
	public static <T> int  findFirstOccurrence (List <T> List ,T cible)
	{int i =0;
		for(T e : List)
		{if(cible.equals(e)) return i;
		i++;	
		}
		return -1;
		
		
		
		
	}
	

    public static void main(String[] args) {
    	
    	List<String> Liste = new ArrayList<>();
    	Liste.add("ab");
    	Liste.add("bbb");
    	
  int k=	findFirstOccurrence(Liste,"ab");
    	System.out.println(k);
    	
    	
    	ass <Integer>a = new ass<>(10);
    	System.out.println(a.toString());    
    	
    	
        try (Scanner scanner = new Scanner(System.in)) {
            // Liste d'étudiants
            List<Etudiant> etudiants = new ArrayList<>();
            etudiants.add(new Etudiant("Ali"));
            etudiants.add(new Etudiant("Alim"));
            etudiants.add(new Etudiant("Mouali"));

            // Élément cible
            Etudiant cible = new Etudiant("Alim");

            // Comparator par nom
            Comparator<Etudiant> comparator = new Comparaison();

          Collections.sort(etudiants ,comparator);
          Set<Etudiant> lk = new TreeSet<>(comparator);
          lk.addAll(etudiants);
          
          for(Etudiant e : etudiants)
          System.out.println(e.toString());
          
                  }
    }
}