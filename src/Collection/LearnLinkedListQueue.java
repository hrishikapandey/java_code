package Collection;

import java.util.LinkedList;
import java.util.Queue;

public class LearnLinkedListQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(12);
        queue.offer(22);
        queue.offer(32);
        queue.add(42);

        System.out.println(queue.poll());
        System.out.println("Queue: " + queue);
        System.out.println(queue.peek());
    }
}
