import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class FindDuplicates {
    void findDuplicate(int[] arr){
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();

        for(int num: arr){
            if(!seen.add(num)){
                duplicate.add(num);
            }
        }
        System.out.println("Duplicate elements: " + duplicate);
    }
    public static void main(String[] args) {
        int[] arr;
        System.out.print("Enter size of array: ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        arr = new int[size];
        System.out.println("Enter elements of array: ");
        for(int i =0; i<size; i++){
            arr[i]=sc.nextInt();
        }
        FindDuplicates fd = new FindDuplicates();
        fd.findDuplicate(arr);
    }
}
