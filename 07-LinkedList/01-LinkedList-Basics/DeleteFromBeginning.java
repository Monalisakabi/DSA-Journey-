public class DeleteFromBeginning {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node deleteFromBeginning(Node head) {

        if (head == null) {
            System.out.println("Linked List is empty");
            return null;
        }

        head = head.next;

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

        System.out.println("Before deletion:");
        display(head);

        head = deleteFromBeginning(head);

        System.out.println("After deletion:");
        display(head);
    }
}