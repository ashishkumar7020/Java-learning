package U11_Collections_Generics.map;

import java.util.HashMap;
import java.util.Map;

public class TestingMap {

    static void main() {
        Map<String , Integer> map = new HashMap<>();

        map.put("Ashish", 1);
        map.put("Himanshu",2);
        map.put("Ankul",3);
        map.put("Kunal",4);
        map.put("Rahul",5);
        map.put("Rohit",6);

        System.out.println(map.size());

        System.out.println(map.get("Ashish"));

        System.out.println(map.containsKey(6));

        System.out.println(map.containsValue("Himanshu"));


        System.out.println(map.remove("Rohit"));

        System.out.println(map.size());


        // iteration :
        for( String key : map.keySet()){
            System.out.printf(" %s %s \n", key , map.get(key));
        }

    }
}
