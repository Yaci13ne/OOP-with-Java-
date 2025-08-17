
public class Personne implements Comparable<Personne>{

	String nom;
	int age;
	
	
	Personne(String nom,int age){
		this.nom= nom;
		this.age = age;	}
	@Override
	public int compareTo(Personne o) {
		
		return Integer.compare( this.age,o.age);// if u swap values it will display decreasing
	}
	
	
	@Override
	public String toString() {
		return "Personne [nom=" + nom + ", age=" + age + "]";
	}

	
	
	
	
}
