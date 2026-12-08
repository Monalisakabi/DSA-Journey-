import java.util.Stack;

public class StackUsingCollections {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);

        System.out.println("Top element: " + stack.peek());

        System.out.println("Removed: " + stack.pop());

        System.out.println("Is Empty: " + stack.isEmpty());

        System.out.println("Stack Size: " + stack.size());

        System.out.println("Final Stack: " + stack);
    }
}