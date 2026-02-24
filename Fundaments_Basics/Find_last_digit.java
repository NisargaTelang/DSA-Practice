import java.util.Scanner;

public class Find_last_digit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number :");
        int num = sc.nextInt();
     
        int last_digit = num % 10;
        System.out.println("LAst digit is : " + last_digit);
         
        int digit = num / 10;
        System.out.println("Number after removing last digit : " + digit);

        sc.close();
    }
}
