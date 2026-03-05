import java.util.*;

public class task2_GetAndContainsKey {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);

        System.out.println("Aida score: " + map.get("Aida"));

        if(map.containsKey("Mira")){
            System.out.println("Mira score: " + map.get("Mira"));
        } else {
            System.out.println("Not found");
        }
    }
}