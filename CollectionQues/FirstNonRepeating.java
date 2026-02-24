import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FirstNonRepeating {
    void firstNonRepeating(String str){
        Map <Character, Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                System.out.println("First non repeating character: " + entry.getKey());
                return;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        FirstNonRepeating fnr = new FirstNonRepeating();
        fnr.firstNonRepeating(str);
    }
}
