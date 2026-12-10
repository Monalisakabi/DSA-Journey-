import java.util.ArrayDeque;
import java.util.Deque;

public class DequeImplementation {

    public static void main(String[] args) {

        Deque<Integer> deque = new ArrayDeque<>();

        // Insert elements
        deque.offerFirst(10);
        deque.offerLast(20);
        deque.offerLast(30);

        System.out.println("Deque: " + deque);

        // Insert at front
        deque.offerFirst(5);

        System.out.println("After inserting at front: " + deque);

        // Delete from front
        deque.pollFirst();

        System.out.println("After deleting from front: " + deque);

        // Delete from rear
        deque.pollLast();

        System.out.println("After deleting from rear: " + deque);

        // View first and last elements
        System.out.println("Front: " + deque.peekFirst());
        System.out.println("Rear: " + deque.peekLast());
    }
}