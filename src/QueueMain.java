import java.util.LinkedList;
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

        System.out.println(queue);
    }
}
