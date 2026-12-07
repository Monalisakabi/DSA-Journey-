import java.util.HashMap;
import java.util.Map;

public class RemoveZeroSumConsecutiveNodes {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node removeZeroSumSublists(Node head) {

        Node dummy = new Node(0);
        dummy.next = head;

        Map<Integer, Node> map = new HashMap<>();

        int prefixSum = 0;
        Node current = dummy;

        // First pass: Store the last occurrence of each prefix sum
        while (current != null) {
            prefixSum += current.data;
            map.put(prefixSum, current);
            current = current.next;
        }

        // Second pass: Remove zero-sum sublists
        prefixSum = 0;
        current = dummy;

        while (current != null) {
            prefixSum += current.data;

            current.next = map.get(prefixSum).next;

            current = current.next;
        }

        return dummy.next;
    }

    static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(-3);
        head.next.next.next = new Node(3);
        head.next.next.next.next = new Node(1);

        System.out.println("Original List:");
        printList(head);

        head = removeZeroSumSublists(head);

        System.out.println("After Removing Zero Sum Nodes:");
        printList(head);
    }
}