package Decision_loops;

import java.util.Scanner;

public class CheckNumberLessThan10 {
    public static void main(String[] arg)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: "); 
        int num = sc.nextInt();

        if(num<10){
            System.out.println(num +" less than 10");
        }else{
            System.out.println(num +" not less than 10");
        }
        sc.close();
    }
   
}
