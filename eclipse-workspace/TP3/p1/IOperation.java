package p1;
import p2.Complexe;
public interface IOperation {
	
   public abstract boolean equals(Object obj) ;
   
   
   default public void display(Complexe c) {
	   System.out.println(c);
};


public  static Complexe sum (Complexe c1,Complexe c2) {
double real = c1.getRe()+ c2.getRe();
double imagin = c1.getIm() + c2.getIm();
   
		return new Complexe(real,imagin);
}


}