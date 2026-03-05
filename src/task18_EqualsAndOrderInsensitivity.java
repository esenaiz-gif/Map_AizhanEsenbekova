import java.util.*;

public class task18_EqualsAndOrderInsensitivity {
    public static void main(String[] args) {

        HashMap<String,Integer> map1 = new HashMap<>();
        map1.put("Aizhan",100);
        map1.put("Nadin",902);

        HashMap<String,Integer> map2 = new HashMap<>();
        map2.put("Nadin",902);
        map2.put("Aizhan",100);

        System.out.println(map1.equals(map2));
        System.out.println(map1.hashCode());
        System.out.println(map2.hashCode());
    }
}