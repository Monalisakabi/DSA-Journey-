import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue {

    Queue<Integer> queue = new LinkedList<>();

    // Push operation
    public void push(int value) {
        queue.add(value);

        int size = queue.size();

        for (int i = 0; i < size - 1; i++) {
            queue.add(queue.remove());
        }
    }

    // Pop operation
    public int pop() {
        if (queue.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        return queue.remove();
    }

    // Get top element
    public int top() {
        if (queue.isEmpty()) {
            return -1;
        }

        return queue.peek();
    }

    // Check whether stack is empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public static void main(String[] args) {

        StackUsingQueue stack = new StackUsingQueue();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.top());
        System.out.println("Removed: " + stack.pop());
        System.out.println("Top element: " + stack.top());
        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}
