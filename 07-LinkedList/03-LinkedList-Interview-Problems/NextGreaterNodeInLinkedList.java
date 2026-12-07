import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class NextGreaterNodeInLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static int[] nextLargerNodes(Node head) {

        List<Integer> values = new ArrayList<>();

        while (head != null) {
            values.add(head.data);
            head = head.next;
        }

        int n = values.size();
        int[] result = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty()
                    && values.get(stack.peek()) < values.get(i)) {

                int index = stack.pop();
                result[index] = values.get(i);
            }

            stack.push(i);
        }

        return result;
    }

    public static void main(String[] args) {

        Node head = new Node(2);
        head.next = new Node(1);
        head.next.next = new Node(5);

        int[] result = nextLargerNodes(head);

        System.out.println("Next Greater Nodes:");
        System.out.println(Arrays.toString(result));
    }
}