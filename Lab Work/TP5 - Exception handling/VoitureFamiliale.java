
public class VoitureFamiliale extends Voiture{


	private int nombreDePlaces;
	
	public VoitureFamiliale(String marque, int année) {
		super(marque, année);
		// TODO Auto-generated constructor stub
	}

	public int getNombreDePlaces() {
		return nombreDePlaces;
	}

	public void setNombreDePlaces(int nombreDePlaces) {
		this.nombreDePlaces = nombreDePlaces;
	}

	
	@Override
	public void afficherDetails(){
		
		System.out.println("marque"+this.marque+",annee:"+this.année);
		
	}


	
	
	
	@Override
	public String toString() {
		return super.toString()+"VoitureFamiliale [nombreDePlaces=" + nombreDePlaces + "]";
	}

	
	
	

	
	
	
}
