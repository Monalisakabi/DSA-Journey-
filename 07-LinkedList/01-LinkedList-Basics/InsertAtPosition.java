public class InsertAtPosition {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node insertAtPosition(Node head, int value, int position) {

        if (position < 1) {
            System.out.println("Invalid position");
            return head;
        }

        Node newNode = new Node(value);

        if (position == 1) {
            newNode.next = head;
            return newNode;
        }

        Node current = head;

        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Invalid position");
            return head;
        }

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }

    static void display(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        System.out.println("Before insertion:");
        display(head);

        head = insertAtPosition(head, 15, 2);

        System.out.println("After insertion:");
        display(head);
    }
}