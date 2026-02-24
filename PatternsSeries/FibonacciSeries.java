package PatternsSeries;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int num1 = 0; 
        int num2 = 1;
        int sum = 0;
         System.out.print("Fibonacci Series: ");
        for(int i=1; i<n; i++ ){
            System.out.print(num1 + " ");
            sum +=num1;
            int temp = num1 + num2;
            num1 = num2;
            num2 = temp;
        }

        System.out.println("Sum " +sum);
        sc.close();
    }
}
