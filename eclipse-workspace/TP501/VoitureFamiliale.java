
public class VoitureFamiliale extends Voiture{
 private int nombreDePlaces;
	public VoitureFamiliale(String marque, int annee) {
		super(marque, annee);
		
	}
	
	
	public int getNombreDePlaces() {
		return nombreDePlaces;
	}
	public void setNombreDePlaces(int nombreDePlaces) {
		this.nombreDePlaces = nombreDePlaces;
	}


	@Override
	public String toString() {
		return "VoitureFamiliale [nombreDePlaces=" + nombreDePlaces + "]";
	}


	@Override
	void afficherDetails() {
		// TODO Auto-generated method stub
		
	}
	
	
	
	
 
	
}
