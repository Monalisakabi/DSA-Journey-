public class ReverseNodesInKGroup {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node reverseKGroup(Node head, int k) {

        if (head == null || k <= 1) {
            return head;
        }

        Node current = head;
        Node previousGroupEnd = null;

        while (current != null) {

            Node groupStart = current;
            Node kth = current;

            // Check whether k nodes are available
            for (int i = 1; i < k && kth != null; i++) {
                kth = kth.next;
            }

            if (kth == null) {
                break;
            }

            Node nextGroupStart = kth.next;

            // Reverse current group
            Node prev = nextGroupStart;
            Node curr = groupStart;

            while (curr != nextGroupStart) {
                Node nextNode = curr.next;
                curr.next = prev;
                prev = curr;
                curr = nextNode;
            }

            // Connect reversed group
            if (previousGroupEnd == null) {
                head = kth;
            } else {
                previousGroupEnd.next = kth;
            }

            previousGroupEnd = groupStart;
            current = nextGroupStart;
        }

        return head;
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
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.println("Original List:");
        printList(head);

        head = reverseKGroup(head, 2);

        System.out.println("After Reversing in Groups:");
        printList(head);
    }
}