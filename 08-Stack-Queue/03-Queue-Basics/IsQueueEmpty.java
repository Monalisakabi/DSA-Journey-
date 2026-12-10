import java.util.LinkedList;
import java.util.Queue;

public class IsQueueEmpty {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        System.out.println("Is queue empty? " + queue.isEmpty());

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);

        System.out.println("Is queue empty? " + queue.isEmpty());
    }
}