package U11_Collections_Generics.collection;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueue {
    static void main() {

        Queue<Integer>  queue = new LinkedList<>();


        queue.add(1);
        queue.offer(2);

        Utility.print(queue);

        System.out.println(queue.peek());

        System.out.println(queue.element());


        System.out.println(queue.remove());

        System.out.println(queue);

        System.out.println(queue.poll());


        System.out.println(queue);

        System.out.println(queue.poll());

        //  System.out.println(queue.remove());

    }




}
