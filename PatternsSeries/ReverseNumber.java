package PatternsSeries;

public class ReverseNumber {
    public static void main(String[] args){
        int num = 12286;
        int ReverseNumber = 0;
        while(num != 0){
            int digit = num % 10;
            ReverseNumber = ReverseNumber* 10 + digit;
            num= num /10;
        }
        System.out.println("Reversed Number is: " + ReverseNumber);
    }
}
