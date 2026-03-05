import java.util.*;

public class task15_FirstNonRepeatingCharacter {
    public static void main(String[] args) {

        String word = "swiss";

        HashMap<Character,Integer> map = new HashMap<>();

        for(char c : word.toCharArray())
            map.put(c,map.getOrDefault(c,0)+1);

        for(char c : word.toCharArray()){
            if(map.get(c) == 1){
                System.out.println(c);
                return;
            }
        }

        System.out.println("None");
    }
}