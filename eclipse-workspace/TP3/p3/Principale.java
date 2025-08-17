package p3;
import p2.Complexe;
public class Principale {

	public static void main(String[] args) {

Complexe c1 = new Complexe(13);
Complexe c2 = new Complexe(6,2);
Complexe c3 =c1.addition(c2);

System.out.println(c3.toString());
c3 = c1.conjugaison(c2);
System.out.println(c3.toString());

Complexe c4 =new Complexe(6,2);
if(c4.equals(c2))
	System.out.println("c4 and c2 are equals ");
else
	System.out.println("are not equals");


System.out.println("---c1 display----");
c4.display(c1);


	}

	
	
}
