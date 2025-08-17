
public class LastPrimeNumber {
	
	
	public class MyClass {
		
		
	    public static int PRIME_VALUE_RANK = 10000;
	}

		
		
	public class PRIME_NUMBERS	{
		int[]T = new int[10001];}
		
		
	
	public static void main(String[] args)
	
	{int currentPrimeNumberIndex=0;
	}
	
    public static boolean isPrime(int n) {
       
        if (n < 2) {
        return false;
        }
       
        for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) {
         return false;
            }
        }
        return true;
    }
    
    
    private static void nextPrime()
    { int number=0,i=0;
    	do {
    
    	if(isprime(number))
    	  number++;
    	 T[i]= number;
    	 
    	 else number++;
    			 
    	
    	i++;
    	}while(i!=10001)
    	
    }
    
    
    
    
    
    
    
    
    
}
	
	
	

	
	
	
	
	
	

