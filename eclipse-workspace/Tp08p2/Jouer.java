import java.util.*;

class Jouer {
public static void main(String args[]) {
Scanner scanner = new Scanner(System.in);

int nombrejoueurs = 0;
int cartesParjoueur = 0;
 
System.out.println("Saisir le nombre de joueurs");
nombrejoueurs = scanner.nextInt();


System.out.println("Saisir le nombre de cartes à distribuer par joueur");
cartesParjoueur = scanner.nextInt();


JeuDeCartes jeu1 = new JeuDeCartes();
JeuDeCartes jeu2 = new JeuDeCartes();
jeu1.fusionner(jeu2);

int totalCartes = jeu1.nombreCartes();
// Vérifiez si le nombre de joueurs multiplié par le nombre de cartes par joueur //ne dépasse pas le nombre total de cartes dans le jeu de cartes
if (nombrejoueurs*cartesParjoueur< totalCartes){
jeu1.distribuerJoueur(nombrejoueurs);
	



} else {
	return;}
}

scanner.close();

}
//Méthode pour mélanger les deux jeux de cartes
public static void melangerJeux(JeuDeCartes jeu1, JeuDeCartes jeu2) {
//Fusionne les deux jeux de cartes en un seul
//Mélange le jeu de cartes fusionné
}
}