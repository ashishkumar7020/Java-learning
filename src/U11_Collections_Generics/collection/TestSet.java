package U11_Collections_Generics.collection;

import java.util.HashSet;
import java.util.Set;

public class TestSet {

    static void main() {
        Set <String> set = new HashSet<>();

        System.out.println(set.add("Ashish"));
        System.out.println(set.add("Siddhartha"));
        System.out.println(set.add("Vibhanshu"));

        Utility.print(set);


        System.out.println(set.add("Ashish"));

        System.out.println(set.size());

        System.out.println(set.contains("Ashish"));
        System.out.println(set.remove("Ashish"));
        System.out.println(set.remove("Ashish"));

        Utility.print(set);
    }
}
