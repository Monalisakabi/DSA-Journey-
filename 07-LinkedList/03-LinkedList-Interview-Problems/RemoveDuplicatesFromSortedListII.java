public class RemoveDuplicatesFromSortedListII {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node removeDuplicates(Node head) {

        Node dummy = new Node(0);
        dummy.next = head;

        Node prev = dummy;
        Node current = head;

        while (current != null) {

            if (current.next != null &&
                current.data == current.next.data) {

                while (current.next != null &&
                       current.data == current.next.data) {
                    current = current.next;
                }

                prev.next = current.next;

            } else {
                prev = prev.next;
            }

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
        head.next.next = new Node(2);
        head.next.next.next = new Node(3);
        head.next.next.next.next = new Node(4);
        head.next.next.next.next.next = new Node(4);
        head.next.next.next.next.next.next = new Node(5);

        System.out.println("Original List:");
        printList(head);

        head = removeDuplicates(head);

        System.out.println("After Removing Duplicates:");
        printList(head);
    }
}