package p1;
import p2.Complexe;

public interface IOperation {
 public boolean equals(Object obj);
 
 
 public default void display(Complexe c) {
		 System.out.println(c);
 }
 
 
 public static Complexe sum (Complexe c1,Complexe c2) {
     return new Complexe(c1.getre() + c2.getre(), c1.getim() + c2.getim());
	 
 }
 
}
