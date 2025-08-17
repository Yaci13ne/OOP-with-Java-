import java.util.ArrayList;


public class Garage {
 static final int capacitéGarage = 10; 
 
 ArrayList <Voiture> aL = new ArrayList<>();
 void ajouter(Voiture v )
 { aL.add(v);}
 
	void afficher() {
 for(Voiture v : aL) {
	 System.out.println(v.toString());
 }}
	
	

 
 int recherche(String marque) {
	 for(Voiture v : aL)
		 if(v.marque==marque) {
			 
			 System.out.println (v.toString());
			return 1; 
		 }
	 
		 return 0;
	 
 }
 
 
 
}
