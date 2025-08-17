
// La classe Video implémente l’interface Comparable
 abstract public class Video implements Comparable {
// Constantes de classes à utiliser dans la comparaison de vidéos
// Ces constantes vous servirons à dire quelle est la vidéo la plus longue ou
// la plus courte. Si la vidéo est une série, vous comparerez les nombres de
// saisons et s’il s’agit de films vous comparerez les durées.
 public static final int PLUSPETITE=1;
public static final int PLUSGRANDE=-1;
public static final int EGALE=0;
String titre;
//Constructeur

public Video(String titre) {
	this.titre=titre;
	
}







// Redéfinissez toString() en utilisant la méthode getClass().getName() pour
// retourner le type de la vidéo (Film ou Serie) puis son titre
public  String toString(){
return "Informations sur "+getClass().getName() +// Film ou Serie
": \n" +"\tTitre: "+titre+"\n" ;
}



}




