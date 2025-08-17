

class Film extends Video {
double durée;
// Contructeur
Film(String titre,double duree)
{
	super(titre);
	this.durée =duree;
	
}


// Une méthode à définir pour que la classe Film soit concrète.

public  int comparerA (Object o)
{ if(o instanceof Film)
{
Film a = (Film) o;
if(this.durée > a.durée) return PLUSGRANDE;

if(this.durée < a.durée) return PLUSPETITE;
		
else return EGALE;

}
return -1111;

}
//Complétez toString() pour prendre en compte la durée
public String toString(){
return super.toString() + "Durée : "+durée;
}}
