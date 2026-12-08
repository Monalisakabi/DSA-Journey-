import java.util.Stack;

public class IsStackEmpty {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        System.out.println("Is Stack Empty? " + stack.isEmpty());

        stack.push(10);
        stack.push(20);

        System.out.println("After Push: " + stack);
        System.out.println("Is Stack Empty? " + stack.isEmpty());

        stack.pop();
        stack.pop();

        System.out.println("After Pop: " + stack);
        System.out.println("Is Stack Empty? " + stack.isEmpty());
    }
}