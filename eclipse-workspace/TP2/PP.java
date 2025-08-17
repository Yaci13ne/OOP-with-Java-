

class PP {
public static void main(String[] args) {
Video v1 = new Film ("Le seigneur des anneaux",2.58);
Video v2 = new Film ("Terminator",1.48);
Video v3 = new Serie ("Dr House",8);
// Création d’une Vidéothèque
Vidéothèque v4 = new Vidéothèque();
// Ajout des vidéos v1, v2 et v3 dans la Vidéothèque
v4.ajouter(v1);
v4.ajouter(v2);
v4.ajouter(v3);

// Affichage de la liste des films de la Vidéothèque______


v4.listerFilm();


//v1 (titre) est plus long (ou plus petit) que v2 (titre)
int cmp = v2.comparerA(v1);

if(cmp == -1)
 System.out.println("v2 est plus petit que v1");
if(cmp==1)
	System.out.println("v2 est plus long que v1 ");
if(cmp == -1111)
	System.out.println("ERROR");
else
	System.out.println("sont egale");

}
}