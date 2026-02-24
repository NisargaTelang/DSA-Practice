package PatternsSeries;
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int tempNum = num;
        int sum =0;
        int count = 0;
        while(tempNum != 0){
            count++;
            tempNum = tempNum / 10;
        }
        tempNum = num;

        while(tempNum != 0){
            int digit = tempNum % 10;
            sum = sum +  (int)Math.pow(digit, count);
            tempNum = tempNum / 10;
        }

        if(sum == num){
            System.out.println(num + " is an Armstrong Number");
        } else {
            System.out.println(num + " is not an Armstrong Number");
        }

        sc.close();
    }
}
