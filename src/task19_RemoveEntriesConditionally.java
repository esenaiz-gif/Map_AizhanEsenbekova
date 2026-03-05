import java.util.*;

public class task19_RemoveEntriesConditionally {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aisuluu",45);
        map.put("Gulnara",50);
        map.put("Elvira",90);

        Iterator<Map.Entry<String,Integer>> it = map.entrySet().iterator();

        while(it.hasNext()){

            Map.Entry<String,Integer> e = it.next();

            if(e.getValue() < 60)
                it.remove();
        }

        System.out.println(map);
    }
}