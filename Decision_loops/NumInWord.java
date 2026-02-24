package Decision_loops;

import java.util.Scanner;

public class NumInWord {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = sc.nextInt();
        String str = "";
        if(num == 0){
            str = "Zero";
        }
        while (num !=0) {
            int digit = num % 10;
            switch (digit) {
                case 0:
                    str = "Zero " + str;
                    break; 
                case 1:
                    str = "One " + str;
                    break;
                case 2:
                    str = "Two " + str;      
                    break;
                case 3:
                    str = "Three " + str;
                    break;
                case 4:
                    str = "Four " + str;
                    break;
                case 5:
                    str = "Five " + str;
                    break;
                case 6:
                    str = "Six " + str;
                    break;
                case 7:
                    str = "Seven " + str;
                    break;
                case 8:
                    str = "Eight " + str;
                    break;
                case 9:
                    str = "Nine " + str;
                    break;
            }
            num = num / 10;
        }
        System.out.println(str);
        sc.close();
    }
}
