import java.util.Stack;

public class PopOperation {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Before Pop: " + stack);

        int removed = stack.pop();

        System.out.println("Removed Element: " + removed);
        System.out.println("After Pop: " + stack);
        System.out.println("Current Top: " + stack.peek());
    }
}