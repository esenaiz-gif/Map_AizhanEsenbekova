import java.util.*;

public class task21_InvertAMap {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Amanat",900);
        map.put("Arina",805);
        map.put("Burul",900);

        HashMap<Integer,List<String>> result = new HashMap<>();

        for(Map.Entry<String,Integer> e : map.entrySet()){

            result.computeIfAbsent(e.getValue(),k->new ArrayList<>()).add(e.getKey());

        }

        System.out.println(result);
    }
}