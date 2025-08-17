package b;
import a.*;
public class B extends A implements I {
 public B(int a){
	 super(a);
 }
 
public void afficher() {
	 
	 System.out.println(this.getA());
 }
	
}
