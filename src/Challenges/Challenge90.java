package Challenges;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class Challenge90 {

    static void main() {

        List<String> list = Arrays.asList("Bear", "Lion", "Ant", "Ashish,", "Ant");


        System.out.println(list);
        sortInDescending(list);
        System.out.println(list);

    }

    public static void sortInDescending(List<String> list) {
        //   Collections.sort(list);


        //
        Collections.sort(list, new Comparator<String>() {
                    @Override
                    public int compare(String s1, String s2) {
                        if (s1.equals(s2)) {
                            return 0;
                        } else if (s1.charAt(0) < s2.charAt(0)) {
                            return 1;
                        }
                        return -1;
                    }
                });


        // Collections.reverse(list);
    }
}

