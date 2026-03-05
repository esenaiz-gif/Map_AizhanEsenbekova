import java.util.*;

public class task9_IterateOverKeys {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);

        for(String key : map.keySet())
            System.out.println(key);

        for(Integer value : map.values())
            System.out.println(value);

        for(Map.Entry<String,Integer> e : map.entrySet())
            System.out.println(e.getKey() + " " + e.getValue());
    }
}