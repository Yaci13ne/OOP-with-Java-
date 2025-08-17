
public abstract class Video implements Comparable {

	final static int pluspet =1;
	final static int plusgra =-1;
	final static int egale =0;
String titre;


Video(String titre){
	
	this.titre = titre ;
	
}






	

public String toString()
{ 
return "Informations sur "+getClass().getName()+// Film ou Serie 
": \n" +"\tTitre: "+this.titre+"\n" ; 
    }








 
	
}


