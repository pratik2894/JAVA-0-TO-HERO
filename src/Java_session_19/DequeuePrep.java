package Java_session_19;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeuePrep {
    public static void main(String[] args) {
        Deque deque = new ArrayDeque();
        deque.add(10);
        deque.add(20);
        deque.add(30);
        deque.add(40);

        deque.removeLast();
        System.out.println(deque);
        System.out.println();
    }
}
