import java.util.Stack;

public class InfixToPostfix {

    static int precedence(char ch) {
        if (ch == '^') return 3;
        if (ch == '*' || ch == '/') return 2;
        if (ch == '+' || ch == '-') return 1;

        return -1;
    }

    static String convert(String infix) {

        StringBuilder postfix = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (char ch : infix.toCharArray()) {

            if (Character.isLetterOrDigit(ch)) {
                postfix.append(ch);
            }

            else if (ch == '(') {
                stack.push(ch);
            }

            else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                stack.pop();
            }

            else {
                while (!stack.isEmpty() &&
                       stack.peek() != '(' &&
                       (precedence(stack.peek()) > precedence(ch) ||
                       (precedence(stack.peek()) == precedence(ch) && ch != '^'))) {

                    postfix.append(stack.pop());
                }

                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        return postfix.toString();
    }

    public static void main(String[] args) {

        String infix = "A+B*C";

        System.out.println("Infix: " + infix);
        System.out.println("Postfix: " + convert(infix));
    }
}