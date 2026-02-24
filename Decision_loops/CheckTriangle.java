package Decision_loops;

public class CheckTriangle {
    public static void main(String[] args){
        int a = 5;
        int b = 7;
        int c = 10;

        if(a + b > c && a + c > b && b + c > a){
            System.out.println("The lengths " + a + ", " + b + ", and " + c + " can form a triangle.");
        }else{
            System.out.println("The lengths " + a + ", " + b + ", and " + c + " cannot form a triangle.");
        }
    }
}
