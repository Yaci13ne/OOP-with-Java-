package exo6;

public class Point {
	
	private double x;
   private double y;
   private double z;


	Point(double x , double y , double z) {		
		this.x = x;
	      this.y= y;
		 this.z= z;

	
}
	
	Point(double x , double y)
{
		 this.x = x;
		this.y= y;
		
	}
	
	Point(double x){
		 this.x = x;
	}	
	
	
	
void translate(double xx) {
	x += xx;
	
}

void translate(double xx , double yy) {
	x+=xx;
	y+=yy;
	
}

void translate(double xx , double yy ,double zz) {
	x+=xx;
	y+=yy;
	z+=zz;
	
}
	




}
