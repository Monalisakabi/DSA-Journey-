import java.util.HashMap;
import java.util.Map;

public class CopyListWithRandomPointer {

    static class Node {
        int data;
        Node next;
        Node random;

        Node(int data) {
            this.data = data;
        }
    }

    static Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        Map<Node, Node> map = new HashMap<>();

        Node current = head;

        // Step 1: Create copies of all nodes
        while (current != null) {
            map.put(current, new Node(current.data));
            current = current.next;
        }

        // Step 2: Connect next and random pointers
        current = head;

        while (current != null) {

            Node copy = map.get(current);

            copy.next = map.get(current.next);
            copy.random = map.get(current.random);

            current = current.next;
        }

        return map.get(head);
    }

    static void printList(Node head) {

        Node current = head;

        while (current != null) {

            int randomValue = current.random == null
                    ? -1 : current.random.data;

            System.out.println(
                    "Data: " + current.data +
                    ", Random: " + randomValue
            );

            current = current.next;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);

        head.random = head.next.next;
        head.next.random = head;
        head.next.next.random = head.next;

        System.out.println("Original List:");
        printList(head);

        Node copiedHead = copyRandomList(head);

        System.out.println("\nCopied List:");
        printList(copiedHead);
    }
}
