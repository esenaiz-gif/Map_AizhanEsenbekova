import java.util.*;

public class task17_DetectDuplicates {
    public static void main(String[] args) {

        String[] items = {"apple","banana","apple","orange","banana","kiwi"};

        HashMap<String,Integer> map = new HashMap<>();

        for(String s : items)
            map.put(s,map.getOrDefault(s,0)+1);

        for(String k : map.keySet()){
            if(map.get(k)==1)
                System.out.println("Unique: " + k);
            else
                System.out.println("Duplicate: " + k + " " + map.get(k));
        }
    }
}