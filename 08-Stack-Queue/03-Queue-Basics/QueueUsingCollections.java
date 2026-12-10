import java.util.LinkedList;
import java.util.Queue;

public class QueueUsingCollections {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        // Insert elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);

        // Remove front element
        System.out.println("Removed: " + queue.poll());

        // View front element
        System.out.println("Front: " + queue.peek());

        System.out.println("Updated Queue: " + queue);
    }
}