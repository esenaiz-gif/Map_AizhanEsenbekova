import java.util.*;

public class task11_FindMaxScoreAndWho {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);

        int max = Integer.MIN_VALUE;
        String name = "";

        for(Map.Entry<String,Integer> e : map.entrySet()){
            if(e.getValue() > max){
                max = e.getValue();
                name = e.getKey();
            }
        }

        System.out.println(name + " " + max);
    }
}