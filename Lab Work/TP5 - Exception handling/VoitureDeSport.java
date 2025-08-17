
public class VoitureDeSport extends Voiture{
	public VoitureDeSport(String marque, int année) {
		super(marque, année);
		// TODO Auto-generated constructor stub
	}


	private int VitesseMax;

	public int getVitesseMax() {
		return VitesseMax;
	}

	public void setVitesseMax(int vitesseMax) {
		VitesseMax = vitesseMax;
	}

	@Override
	public String toString() {
		return super.toString()+"VoitureDeSport [VitesseMax=" + VitesseMax + "]";
	}
	
	
	@Override
	public void afficherDetails(){
		
		System.out.println("marque"+this.marque+",annee:"+this.année);
		
	}

	

}
