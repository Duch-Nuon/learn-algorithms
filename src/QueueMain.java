import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueMain {
    static void main(String[] args) {
        // Queue = FIFO data structure. First-In First-Out (ex. A line of people)
        //          A collection designed for holding elements prior to processing
        //          Linear data structure

        //          add = enqueue, offer()
        //          remove = dequeue, poll()

        Queue<String> queue = new LinkedList<String>();

        queue.offer("A");
        queue.offer("B");
        queue.offer("C");

        queue.poll();

        // Priority Queue = A FIFO data structure that serves elements with the highest priorities
        //                  first before elements with lower priority
        Queue<Double> priorityQueue = new PriorityQueue<>();

        priorityQueue.offer(3.0);
        priorityQueue.offer(4.0);
        priorityQueue.offer(5.0);
        priorityQueue.offer(2.4);
        priorityQueue.offer(2.3);
        priorityQueue.offer(1.0);

        while (!priorityQueue.isEmpty()){
            System.out.println(priorityQueue.poll());
        }

        System.out.println(queue);
    }
}
