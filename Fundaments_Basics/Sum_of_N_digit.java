import java.util.Scanner;

public class Sum_of_N_digit {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int digit =0;
        while(num!=0){
            digit = digit+ num%10;
            num = num/10;
        }
        System.out.println("Sum of N digit is : " + digit);
        sc.close();
    }
}
