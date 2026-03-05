import java.util.*;

public class task7_PutIfAbsent {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();

        map.put("Aida",85);

        map.putIfAbsent("Aida",90);
        /*it only puts the value Aida 90 ONLY!
        ONLY! when the value likeAida is absent
         */
        map.putIfAbsent("Mira",88);

        System.out.println(map);

        HashMap<String,Integer> map2 = new HashMap<>();

        map2.put("Aisuluu",200);
        map2.put("Jibek",300);

        map2.putIfAbsent("Aida",90);
        /*
        Now it puts the value
        because map didn't contain the value Aida
         */
        map2.putIfAbsent("Mira",88);

        System.out.println(map2);
    }
}