package StringAndArrays;

import java.util.Arrays;
import java.util.Scanner;

public class MoveZeros {
    void moveZeros(int[] arr, int size){
        int j =0;
        for(int i =0; i<size; i++){
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] arr ;
        System.out.print("Enter size of array: ");
        Scanner sc = new Scanner(System.in);    
        int size = sc.nextInt();
        arr = new int[size];
        System.out.println("Enter elements of array: ");
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }
        MoveZeros mz = new MoveZeros();
        mz.moveZeros(arr, size);

    }
}
