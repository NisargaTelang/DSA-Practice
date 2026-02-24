public class Swap {
    public static void main(String[] args){
       //using third variable
       int a=10, b=20, temp;
         System.out.println("Before Swapping: a = " + a + ", b = " + b);
         temp =a; a =b;
         b = temp;
         System.out.println("After Swapping: a = " + a + ", b = " + b);
       
        //without using third variable
        int num1 = 10;
        int num2 = 20;  
        System.out.println("Before Swapping: num1 = " + num1 + ", num2 = " + num2);
        num1 = num1 +num2;
        num2 = num1-num2;
        num1 = num1 -num2;
        System.out.println("After Swapping: num1 = " + num1 + ", num2 = " + num2);

        //Swap using bitwise XOR operator
        int x =10, y =20;
        System.out.println("Before Swapping: x = " + x + ", y = " + y);
        x = x^ y;
        y = x ^y;
        x = x ^ y;
        System.out.println("After Swapping: x = " + x + ", y = " + y);

        //Swap using multiplication and division
        int p =10, q =20;   
        System.out.println("Before Swapping: p = " + p + ", q = " + q);
        p = p * q;
        q = p / q;  
        p = p / q;
        System.out.println("After Swapping: p = " + p + ", q = " + q);
    }
}
