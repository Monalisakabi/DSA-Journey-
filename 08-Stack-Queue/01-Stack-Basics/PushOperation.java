import java.util.Stack;

public class PushOperation {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);

        System.out.println("Before Push: " + stack);

        stack.push(30);

        System.out.println("After Push: " + stack);
        System.out.println("Top Element: " + stack.peek());
    }
}