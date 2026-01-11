package U11_Collections_Generics.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
;

public class TestCollections {

    static void main() {
        List<Integer> list = new ArrayList<>();


        list.add(4);
        list.add(2);
        list.add(1);
        list.add(9);

        Utility.print(list);

        Collections.sort(list);
        Utility.print(list);

       Collections.reverse(list);
       Utility.print(list);


       List<Integer>  unmodifiable = Collections.unmodifiableList(list);
         //   unmodifiable.add(7);
       // Throw Exception






    }
}
