
public abstract class Voiture {
String marque ;
int année;
public Voiture(String marque, int année) {
	super();
	this.marque = marque;
	this.année = année;
}

public abstract void afficherDetails();


public String toString() {
	return this.getClass().getName();
	
}

}
