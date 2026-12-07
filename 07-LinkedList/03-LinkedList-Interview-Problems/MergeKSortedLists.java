import java.util.PriorityQueue;

public class MergeKSortedLists {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node mergeKLists(Node[] lists) {

        PriorityQueue<Node> pq =
                new PriorityQueue<>((a, b) -> a.data - b.data);

        for (Node node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }

        Node dummy = new Node(0);
        Node tail = dummy;

        while (!pq.isEmpty()) {

            Node smallest = pq.poll();

            tail.next = smallest;
            tail = tail.next;

            if (smallest.next != null) {
                pq.add(smallest.next);
            }
        }

        tail.next = null;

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

        Node[] lists = new Node[3];

        // List 1: 1 -> 4 -> 5
        lists[0] = new Node(1);
        lists[0].next = new Node(4);
        lists[0].next.next = new Node(5);

        // List 2: 1 -> 3 -> 4
        lists[1] = new Node(1);
        lists[1].next = new Node(3);
        lists[1].next.next = new Node(4);

        // List 3: 2 -> 6
        lists[2] = new Node(2);
        lists[2].next = new Node(6);

        Node result = mergeKLists(lists);

        System.out.println("Merged Sorted List:");
        printList(result);
    }
}
