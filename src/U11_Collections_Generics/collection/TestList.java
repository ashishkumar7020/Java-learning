package U11_Collections_Generics.collection;

import java.util.ArrayList;
import java.util.List;

public class TestList {

    static void main() {
        List<String> strList = new ArrayList<>();

      // Generics are compile time
        strList.add("Ashish");   // 0
        strList.add("Kumar");   // 1
        strList.add("GEHU");  // 2
        strList.remove("Ashish");
        for (String s : strList){
            System.out.print(s);
        }

        strList.remove("GEHU");

        for(String s : strList){
            System.out.println(s);
        }

        if (strList.contains("Kumar")){
            System.out.println("True");
            System.out.println(strList.indexOf("Kumar"));
        }else{
            System.out.println("false");
        }
        strList.add(1,"New");

        for (String s : strList) {
            System.out.print(s);
        }




    }
}
