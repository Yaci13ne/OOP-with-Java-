
class Serie extends Video {
int nombreSaisons;
// Contructeur

Serie(String titre,int nbrSaisons)
{
	super(titre);
	this.nombreSaisons=nbrSaisons;
	
}
public int comparerA (Object o)
{ if(o instanceof Serie)
{
Serie b = (Serie) o;
if(this.nombreSaisons > b.nombreSaisons) return PLUSGRANDE;

if(this.nombreSaisons < b.nombreSaisons) return PLUSPETITE;
		
else return EGALE;

}
 return -1111;
}

//CompléteztoString() pour prendre en compte le nombre de saisons
public String toString(){
	  return super.toString() + ", nombre de saison: "+nombreSaisons;
	}
}