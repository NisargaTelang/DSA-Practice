import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDupl {
    void removeDupl(String str){
        Set<Character> set = new LinkedHashSet<>();

        for(char ch : str.toCharArray()){
            set.add(ch);
        }

        StringBuilder result = new StringBuilder();

        for(Character ch : set){
            result.append(ch);
        }

        System.out.println("After removing duplicates: " + result);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();
        RemoveDupl rDupl =  new RemoveDupl();
        rDupl.removeDupl(str);
    }
}