import java.util.*;

public class task8_Replace {
    public static void main(String[] args) {

        HashMap<String,Integer> map = new HashMap<>();

        map.put("Aida",85);

        map.replace("Aida",85,86);
        //old value is replaced by new
        map.replace("Aida",91);

        System.out.println(map);

        map.replace("NonExisting",100);
        //it doent exist thats why we dont see any change
        System.out.println(map);
    }
}