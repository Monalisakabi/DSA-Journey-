import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseQueue {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println("Original Queue: " + queue);

        Stack<Integer> stack = new Stack<>();

        // Move queue elements into stack
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        // Move stack elements back into queue
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }

        System.out.println("Reversed Queue: " + queue);
    }
}