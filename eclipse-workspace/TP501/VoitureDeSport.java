
public class VoitureDeSport extends Voiture{
public VoitureDeSport(String marque, int annee) {
		super(marque, annee);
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
	return "VoitureDeSport [VitesseMax=" + VitesseMax + "]";
}

@Override
void afficherDetails() {
	// TODO Auto-generated method stub
	
}



}
