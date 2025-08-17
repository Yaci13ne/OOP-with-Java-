
public class Personne implements Comparable<Personne>{
String nom;
int age;


public Personne(String nom, int age) {
	super();
	this.nom = nom;
	this.age = age;
}


public int compareTo(Personne p1)
{
	if(this.age>p1.age) return 1;
	else return -1;
}


@Override
public String toString() {
	return "Personne [nom=" + nom + ", age=" + age + "]";
}




}
