
public abstract class Voiture {
	String marque ;
	int annee;
	public Voiture(String marque, int annee) {
		super();
		this.marque = marque;
		this.annee = annee;
	}
	
	abstract void afficherDetails();
	
	@Override
	public String toString() {
		return getClass().getName();
	}

	
	
	
	
}
