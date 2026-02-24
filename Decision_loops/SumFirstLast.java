package Decision_loops;

public class SumFirstLast {
    public static void main(String[] args){
        int number = 912332425;
        int lDigit = number %10;

        while(number != 0){
            number = number / 10;
            if(number < 10){
                break;
            }
        }
        System.out.println("First digit is: " + number);
        System.out.println("Last digit is: " + lDigit);
        System.out.println("Sum of first and last digit is: " + (lDigit + number));
    }
}
