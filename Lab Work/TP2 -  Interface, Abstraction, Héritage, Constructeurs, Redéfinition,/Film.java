class Film extends Video { 


	double durée; 
	
	
    Film(String titre,double durée) {
		super(titre);
		this.durée = durée;
	}
 

    
    
    
    
 
public String toString(){
	return super.toString()+" duree "+this.durée; 
     
    }







@Override
public int comparerA(Object o) {
	
	 Film f = (Film) o;
	if(f.durée> this.durée ) return pluspet;
	if(f.durée == this .durée) return egale;
	else return plusgra;
	

} 
}