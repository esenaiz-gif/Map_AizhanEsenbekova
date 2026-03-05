import java.util.*;

public class task13_CharacterFrequency {
    public static void main(String[] args) {

        String word = "Mississippi";

        HashMap<Character,Integer> map = new HashMap<>();

        for(char c : word.toCharArray())
            map.put(c,map.getOrDefault(c,0)+1);

        System.out.println(map);
    }
}