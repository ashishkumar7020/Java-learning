package U11_Collections_Generics.collection;

import java.util.Collection;
import java.util.Objects;

public class Utility {

    public static void print(Collection collection){
        System.out.println("Collection is :");
        for (Object ob : collection){
            System.out.printf("%s ",ob);
        }
        System.out.println();
    }
}
