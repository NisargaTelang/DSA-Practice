import java.util.Scanner;

public class AruthmaticOperation {
    public static void main (String[] args){
        int num1, num2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number one: ");
        num1 = sc.nextInt();
        System.out.println("Enter Number two: ");
        num2 = sc.nextInt();

        System.out.println("Addition: " + (num1+num2));
        System.out.println("Substraction: "+ ( num1-num2));
        System.out.println("Multiplication: "+(num1*num2));
        System.out.println("Division: "+(num1/num2));

        sc.close();
    }
}
