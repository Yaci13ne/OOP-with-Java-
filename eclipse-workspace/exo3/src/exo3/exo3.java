package exo3;
import java.util.Scanner;
public class exo3 {
	
	
public static void main(String[] args){
	
	Scanner scanner = new Scanner(System.in);


System.out.println("Enter an integer N :");
int N = scanner.nextInt();
int cmp = 0;

System.out.println("Display even numbers that are less or equal  "+N);
for (int i=0 ; i <= N ; i++)
{
	if(i%2==0)
	{ cmp++;
	System.out.println(+i);
	}
}
	System.out.print("Number of even :"+cmp);
	
	
}
}
