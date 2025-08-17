import java.util.*;
public class Garage {
static int capacitegarage = 10;

ArrayList<Voiture> aL = new ArrayList<>();

void ajouter(Voiture v) {
	
aL.add(v);
}


void afficher () {
	for(Voiture e : aL)
	{
		e.afficherDetails();
		
	}
	
	
}

Voiture rechercherParMarque(String marque) {
    for (Voiture v : aL) {
        if (v.marque==marque) {
            return v;
        }
    }
    return null;
}
}


