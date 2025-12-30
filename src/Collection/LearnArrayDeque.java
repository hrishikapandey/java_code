package Collection;

import java.util.ArrayDeque;

public class LearnArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        arrayDeque.offer(10);
        arrayDeque.offerFirst(20);
        arrayDeque.offerLast(30);
        arrayDeque.offer(40);

        System.out.println("ArrayDeque: " + arrayDeque);
    }
}
