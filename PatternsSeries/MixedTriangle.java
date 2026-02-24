package PatternsSeries;

public class MixedTriangle {
    public static void main(String[] args){
        int n = 5;
        for(int i =0; i<n; i++){
            for(int j = n; j>i; j--){
                System.out.println(" ");
            }

            for(int k =0; k<=i; k++){
                if(k != i){
                    System.out.print((k+1) + " ");
                } else {
                    System.out.print("* ");
                }
         }
            System.out.println();
        }
    }
}
