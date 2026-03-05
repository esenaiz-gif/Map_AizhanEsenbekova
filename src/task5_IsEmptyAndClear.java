import java.util.*;

public class task5_IsEmptyAndClear {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aizhan",100);
        map.put("Aisuluu",150);
        map.put("Elvira",200);

        System.out.println(map.isEmpty()); //we see that map is not empty

        map.clear();

        System.out.println(map.isEmpty()); //now it is empty
    }
}