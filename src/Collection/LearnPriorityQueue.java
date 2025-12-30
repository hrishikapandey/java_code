package Collection;

import java.util.PriorityQueue;
import java.util.Queue;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;

public class LearnPriorityQueue {
    public static void main(String[] args) {
//        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
//        priorityQueue.offer(45);
//        priorityQueue.offer(12);
//        priorityQueue.offer(78);
//        priorityQueue.offer(5);
//
//        System.out.println("Priority Queue: " + priorityQueue);
//
//        priorityQueue.poll();
//        System.out.println("After polling, Priority Queue: " + priorityQueue);

        Queue<Integer> queue = new ConcurrentLinkedQueue<>() ;

        queue.add(10);
        queue.add(30);
        queue.add(20);
        queue.add(5);
        System.out.println("Priority Queue: " + queue);















    }
}
