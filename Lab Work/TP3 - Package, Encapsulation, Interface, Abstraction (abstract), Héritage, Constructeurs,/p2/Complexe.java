package p2;

public class Complexe {
private double re ;
private double im;


void setre(double re)
{
	this.re = re;
	
}
double getre() {
	return re;
}


public void setim(double re)
{
	this.im = im;
	
}
public double getim() {
	return im;
	
}


public Complexe (){
	this(0,0);
	
}

public Complexe( double re, double im)
{ this.re = re;
this.im = im;
}

public Complexe(double x)
{
  this(x,0);	
}

public Complexe (Complexe c)
{
  this.re = c.re;
  this.im = c.im;

}

public boolean equals(Object obj) {
	Complexe r = (Complexe)obj;
	
	if(r.re==this.re && r.im==this.im) return true;
	else return false;
	
	
}

}
