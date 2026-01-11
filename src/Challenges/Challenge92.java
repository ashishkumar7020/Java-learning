package Challenges;

import java.util.Arrays;
import java.util.List;

public class Challenge92 {

    static void main() {

        List<Integer> list = Arrays.asList(1, 4, 7, 8, 9, 8);

        System.out.println(list);

        swap(list , 2, 5);
        System.out.println(list);

    }


    public static void swap(List<Integer>list , int x , int y){

       int swap = list.get(x) ;
       list.set(x , list.get(y));
       list.set(y , swap);



    }

}
