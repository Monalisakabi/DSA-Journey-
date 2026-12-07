public class PartitionList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node partition(Node head, int x) {

        Node smallDummy = new Node(0);
        Node largeDummy = new Node(0);

        Node small = smallDummy;
        Node large = largeDummy;

        Node current = head;

        while (current != null) {

            if (current.data < x) {
                small.next = current;
                small = small.next;
            } else {
                large.next = current;
                large = large.next;
            }

            current = current.next;
        }

        large.next = null;
        small.next = largeDummy.next;

        return smallDummy.next;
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
        head.next = new Node(4);
        head.next.next = new Node(3);
        head.next.next.next = new Node(2);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(2);

        System.out.println("Original List:");
        printList(head);

        head = partition(head, 3);

        System.out.println("Partitioned List:");
        printList(head);
    }
}
