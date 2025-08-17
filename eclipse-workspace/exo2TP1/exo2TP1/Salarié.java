package exo2TP1;

public class Salarié extends Personne {
	static int aF = 300;
	double salaire;

	
	Salarié (String name,double salaire){
		this.name = name;
		this.salaire = salaire;
		
	}
	
	
	Salarié (String name,int childnbr,double salaire){
		
		this.name = name;
		this.childnbr=childnbr;
		this.salaire=salaire;
		
	}
	
	
static void modifieaF (int newaf)
{
	aF = newaf;
}

int primeAF ()
{ int total = aF * this.childnbr ;
	return total;
}



public void afficher() {
	
	super.afficher();
	int prime=primeAF();
	System.out.println("-le salaire est :"+salaire+", la prime est "+prime);
	
}
	
}






