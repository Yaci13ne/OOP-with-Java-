import java.util.*;

public class JeuDeCartes {
private LinkedList<String> jeuDeCartes;

public void initialiser() {
    jeuDeCartes = new LinkedList<>();
    String[] couleur = new String[] {"pique", "coeur", "carreau", "trèfle"};
    String[] valeur = new String[] {"as", "2", "3", "4", "5", "6", "7", "8", "9", "10", "valet", "dame", "roi"};

    for (String c : couleur) {
        for (String v : valeur) {
            jeuDeCartes.add(v + " de " + c);
        }
    }
}

		// Mélangez les cartes dans le jeu de cartes en utilisant shuffle() de Collections
		public void melanger() {Collections.shuffle(jeuDeCartes);

		}
		
		
		
		public List<String> distribuerJoueur(int n) {
		    List<String> joueur = new LinkedList<>();
		    for (int i = 0; i < n; i++) {
		        if (jeuDeCartes.isEmpty()) {
		            break;   }
		        joueur.add(jeuDeCartes.removeFirst());
		    }
		    return joueur;
		}

		public void fusionner(JeuDeCartes autreJeu) {

			jeuDeCartes.addAll(autreJeu.jeuDeCartes);
			autreJeu.jeuDeCartes.clear();
		}
		
		
		public int nombreCartes() {
return jeuDeCartes.size();

		
		}

}
