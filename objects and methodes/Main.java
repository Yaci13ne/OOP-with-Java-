public class Main {
	
	//how to pass object to functions knowing that in java there is no (passing by reference)????
	//check word file

	//static to avoid using object in main
	public static int add(int a , int b)
	{
		int c = a+b;
		return c;
		
	}
	
	
	
	
	

	public static void main(String[] args) {
				int k = add(54,6);
				
				
				Math n1 = new Math(3);
				Math n2 = new Math(10);
				//declare help (it contain NULL)
		Math help = new Math();
		 //in case you don't want to use help use static and math.addition
		 Math n3 = help.addition(n1, n2);
		System.out.println("the value of normal addition is " +k);
		System.out.println("the adress is " +n3+ "the value is " +n3.val);
		
		
	Math a1 = new Math(4);
		Math a2 = new Math(5);
	Math a3 = a1.multip(a2);
	System.out.println("the multip is " +a3.val);
	
	
	
	}

}
