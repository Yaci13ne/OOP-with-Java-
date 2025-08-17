package exo2TP1;

public class Personne {
	String name;
	int childnbr;
	
	
	Personne(){
		this("sans nom",0);
	}
	
	Personne(String name,int childnbr)
	{
		this.name=name;
		this.childnbr=childnbr;
		
	}
	
	
void afficher() {
	
	System.out.println("the name:"+this.name+",number of childs:"+this.childnbr+".");
	}
	
void modifie(String name,int n)
{
	
	this.name=name;
	this.childnbr=n;
}



}
