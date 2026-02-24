import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CharacterFrequency {
    void charFrequency(String str){
        Map<Character, Integer> map = new HashMap<>();
        
        for(char ch : str.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch,( map.get(ch)+1));
            }else{
                map.put(ch,1);
            }
        }

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        CharacterFrequency cFreq = new CharacterFrequency();
        cFreq.charFrequency(str);
    }
}
