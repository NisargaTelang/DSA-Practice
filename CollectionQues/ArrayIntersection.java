import java.util.HashSet;
import java.util.Set;

public class ArrayIntersection {
    void findIntersection(int[] arr1, int[] arr2){
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for(int num : arr1){
            set1.add(num);
        }

        for(int num : arr2){
            if(set1.contains(num)){
                result.add(num);
            }
        }

        System.out.println("Intersection of two arrays: " + result);

    }
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 4, 5, 6};
        int[] arr2 = {2, 3, 5, 7};

        ArrayIntersection ai = new ArrayIntersection();
        ai.findIntersection(arr1, arr2);
       
    }
}
