
public class Principale {
  public static void main(String [] args) {
	  
	  Garage g1 = new Garage();
	  VoitureFamiliale ff1 = new VoitureFamiliale("honda",2005);
	  VoitureDeSport fs1 = new VoitureDeSport("supra",2011);
	  fs1.setVitesseMax(100);
	  ff1.setNombreDePlaces(4
			  );
	  g1.ajouter(ff1);
	  g1.ajouter(fs1);
	  
	  g1.afficher();
	  
	if(  g1.recherche("honda")==1)
	{
		g1.afficher();
	}
  }

}