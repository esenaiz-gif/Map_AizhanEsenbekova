import java.util.*;

public class task4_RemoveByKey {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);

        System.out.println("Our Old Map: " + map);

        System.out.println("\nWe removed Azat: " + map.remove("Azat"));
        System.out.println("We try to remove NonExisting: " + map.remove("NonExisting"));
        System.out.println("We see that it doesn't contain NonExisting value, because it shows null");

        System.out.println("\nOur new Map: " + map);
    }
}