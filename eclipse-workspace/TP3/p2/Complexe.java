package p2;
import p1.IOperation;

public class Complexe implements IOperation {
private double re;
private double im;
public double getRe() {
	return re;
}
public void setRe(double re) {
	this.re = re;
}
public double getIm() {
	return im;
}
public void setIm(double im) {
	this.im = im;
}

public Complexe(){
	re=0;
	im=0;
	
}

public Complexe(double x){
	re =x;
	im=0;
}
/* Un constructeur prenant deux arguments x et y pour initialiser 

respectivement la partie réelle et la partie imaginaire du nombre complexe.
*/
public Complexe (double x , double y)
{
	re =x;
	im =y;
}
//• Constructeur prenant un objet Complexe pour initialiser un nouveau Complexe
public Complexe(Complexe c){
	this(c.re, c.im);
	}

/*• Une méthode equals(Object obj) pour comparer deux nombres complexes. 
Les nombres complexes sont considérés égaux si leurs parties réelles et imaginaires correspondent.*/
public boolean equals(Complexe obj) {
	if( this.re ==obj.re && this.im == obj.im) return true;
	else return false;
}


public Complexe addition (Complexe c)
{ return new Complexe(c.re+this.re,c.im+this.im);
	
}


public Complexe soustraction (Complexe c)
{ return new Complexe(c.re-this.re,c.im-this.im);
	
}



public Complexe conjugaison (Complexe c)
{ return new Complexe(c.re,c.im*(-1));
	
}


public Complexe multiplication(Complexe c)
{
	
	return new Complexe(((this.re)*(c.re) - (this.im)*(c.im)),(c.im + this.im*c.re));
}

public double module(Complexe c)
{
	return Math.sqrt(Math.pow(c.re,2)+Math.pow(c.im,2));
}

@Override
public String toString() {
	return "Complexe [re=" + re + ", im=" + im + "]";
}



}
