public class DeleteByValue {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node deleteByValue(Node head, int value) {

        if (head == null) {
            System.out.println("Linked List is empty");
            return null;
        }

        if (head.data == value) {
            return head.next;
        }

        Node current = head;

        while (current.next != null && current.next.data != value) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Value not found");
            return head;
        }

        current.next = current.next.next;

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
        head.next.next.next = new Node(40);

        System.out.println("Before deletion:");
        display(head);

        head = deleteByValue(head, 30);

        System.out.println("After deletion:");
        display(head);
    }
}