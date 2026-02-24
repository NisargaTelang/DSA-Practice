package StringAndArrays;

import java.util.Scanner;

public class SecondLagrgest {
    
    void findSecondLargest(int[] arr){
        int large = Integer.MIN_VALUE;
        int secondLarg = Integer.MIN_VALUE;

        for(int num : arr){
            if(num>large){
                secondLarg = large;
                large = num;
            }else if(num>secondLarg && num != large){
                secondLarg = num;
            }
        }

        if(secondLarg == Integer.MIN_VALUE || secondLarg == large)
            System.out.println("No Second Large");
        else
            System.out.print("Second Largest : " + secondLarg);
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

        SecondLagrgest sl = new SecondLagrgest();
        sl.findSecondLargest(arr);
    }
}
