import java.util.*;

public class task22_TopKFrequentWords {
    public static void main(String[] args) {

        String text = "Spring in Kochkor brings flowers, flowers everywhere and fresh, fresh air.";

        String[] words = text.split(" ");

        HashMap<String,Integer> map = new HashMap<>();

        for(String w : words)
            map.put(w,map.getOrDefault(w,0)+1);

        ArrayList<Map.Entry<String,Integer>> list =
                new ArrayList<>(map.entrySet());

        list.sort((a,b) -> b.getValue() - a.getValue());

        for(int i=0;i<2;i++)
            System.out.println(list.get(i));
    }
}