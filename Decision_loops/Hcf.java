package Decision_loops;

import java.util.Scanner;

public class Hcf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st Number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter Secound number :");
        int num2 = sc.nextInt();

        while(num2!=0){
            int temp = num1 %num2;
            num1 = num2;
            num2 = temp;
        }
        System.out.println("HCF " + num1);
        sc.close();
    }

}
