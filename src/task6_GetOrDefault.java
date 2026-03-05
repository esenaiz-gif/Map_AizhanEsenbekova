import java.util.*;

public class task6_GetOrDefault {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        map.put("Azat", 92);

        String[] names = {"Aida", "Azat", "Mira"};

        for (String name : names) {
            int score = map.getOrDefault(name, -1);

            if (score == -1)
                System.out.println(name + ": Not found");
            else
                System.out.println(name + ": " + score);
        }
    }
}