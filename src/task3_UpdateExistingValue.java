import java.util.*;

public class task3_UpdateExistingValue {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);

        System.out.println("Old Map: " + map);

        Integer old = map.put("Dana",80);

        System.out.println("Old value: " + old);

        System.out.println("New Map: " + map);

        System.out.println("New Value: " + map.get("Dana"));
    }
}