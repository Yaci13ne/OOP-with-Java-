
public class Math {
int val; // if you use private int you have to use the getter  //14//

 Math(int val)
 {
	 this.val = val;
	}
 Math()
 {
	
	}
 
 /*
  *public int getVal()
  *{
  * return val;
  *
  *} 
  */
  
 
  public /*static*/ Math addition(Math n1, Math n2)
  {
	  Math n3 = new Math();
			  n3.val = n1.val + n2.val;
	  
	  return n3;
	  
  }
 
 
  public Math multip(Math a2)
  {
	  Math a3 = new Math();
	  a3.val = this.val * a2.val;
	  return a3;
  }
 
 
 
 
 
}
