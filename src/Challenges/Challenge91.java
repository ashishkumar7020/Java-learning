package Challenges;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Challenge91 {

    static void main() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 4, 4, 4);

        System.out.println(Collections.frequency(list,4));
        System.out.println(Collections.frequency(list,8));





    }

}
