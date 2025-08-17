package exo2;
import java.util.Scanner;

public class exo2 {

    public static void main(String[] args) {

        int N, sum = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        N = scanner.nextInt(); 

        for (int i = 0; i <= N; i++) {
            sum += i;
        }

        System.out.println("The sum of the first " + N + " integers is: " + sum); 
    }
}