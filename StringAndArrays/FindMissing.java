package StringAndArrays;

import java.util.Scanner;

public class FindMissing {
    void findMissingNumber(int[] arr, int size){
        int sum = 0;
        int sumofN = (size + 1) *(size+2)/2;
        for(int i = 0; i<size; i++){
            sum+=arr[i];
        }

        System.out.println("Missing number is: " + (sumofN - sum));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr ;
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        arr = new int[size];
        System.out.println("Enter elements of array: ");
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt();
        }

        FindMissing fm = new FindMissing();
        fm.findMissingNumber(arr, size);
    }
}
