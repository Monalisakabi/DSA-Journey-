public class DeleteNodeInLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static void deleteNode(Node node) {

        if (node == null || node.next == null) {
            System.out.println("Node cannot be deleted.");
            return;
        }

        node.data = node.next.data;
        node.next = node.next.next;
    }

    static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(4);
        head.next = new Node(5);
        head.next.next = new Node(1);
        head.next.next.next = new Node(9);

        System.out.println("Original List:");
        printList(head);

        deleteNode(head.next);

        System.out.println("After Deleting Node 5:");
        printList(head);
    }
}