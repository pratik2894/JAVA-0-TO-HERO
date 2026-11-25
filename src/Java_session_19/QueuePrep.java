package Java_session_19;

import java.util.Comparator;
import java.util.PriorityQueue;

public class QueuePrep {
    public static void main(String[] args) {
        PriorityQueue queue = new PriorityQueue(Comparator.reverseOrder());
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(0);
        // 1 <- 2 <- 3 <- 4 FIFO
        for(Object myqueue : queue){
            System.out.print(myqueue + " ");
        }
        System.out.println();

        // Priority queue --> Heap data-structure
        // smallest element at first
        //     0
        // 10    20 30
        System.out.println("Element removed from queue ");
        System.out.println(queue.poll());
        System.out.println(queue.poll());




    }
}
