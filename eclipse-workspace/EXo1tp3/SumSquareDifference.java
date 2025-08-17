import java.util.Scanner;

public class SumSquareDifference { 
	static int N =100;

  
    public static int SumSquare(int N) {
        int Sum = 0;
        for (int i = 1; i <= N; i++) { 
            Sum += i * i; 
        }
        return Sum;
    }
    
    
    
    public static int SumSquare2(int N) {
        int Sum = 0;
        
        for (int i = 1; i <= N; i++) { 
            Sum += i; 
        }
        Sum = Sum*Sum;
        return Sum;
    }
    

    public static void main(String[] args) {
    	/* System.out.println("Enter a value: ");
        Scanner scanner = new Scanner(System.in);
        
        int number = scanner.nextInt();
        
        */
        int The_sum = SumSquare(N);
        
        
        System.out.println("The sum of squares: " + The_sum);
       
        int The_sum2 = SumSquare2(N);
        System.out.println("The square of sum: " +The_sum2);
        
        System.out.printf("The difference : %d",The_sum2-The_sum);
       
    } 
}
