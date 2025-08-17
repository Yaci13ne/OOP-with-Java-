 
class Serie extends Video { 
int nombreSaisons; 
 Serie(String titre , int nombreSaisons)
 {
	 super(titre);
	 this.nombreSaisons=nombreSaisons;
	 
 }

 
 

@Override
public int comparerA(Object o) {
	
	 Serie f = (Serie) o;
	if(f.nombreSaisons> this.nombreSaisons ) return pluspet;
	if(f.nombreSaisons == this .nombreSaisons) return egale;
	else return plusgra;
	

} 
 
 
 
 

 

public String toString(){
	return super.toString()+" ss "+this.nombreSaisons; 
    
   }

} 