package exo4;

import java.util.Scanner;
public class exo4 {

    public static void main(String[] args) {

        int N, sum = 0;

        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Enter a value less than or equal 9:");
            N = scanner.nextInt();
            
        } while (N > 9 || N<=0 ); 
        System.out.println("Multiplication table for " + N + ":");
        for (int i = 0; i <= 10; i++) {
            
            System.out.printf("%d * %d = %d%n", N, i, N * i); 
        }
    }
}
