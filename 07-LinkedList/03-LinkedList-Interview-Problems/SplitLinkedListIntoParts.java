public class SplitLinkedListIntoParts {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node[] splitList(Node head, int k) {

        Node[] result = new Node[k];

        int length = 0;
        Node current = head;

        while (current != null) {
            length++;
            current = current.next;
        }

        int baseSize = length / k;
        int extraNodes = length % k;

        current = head;

        for (int i = 0; i < k; i++) {

            result[i] = current;

            int partSize = baseSize;

            if (i < extraNodes) {
                partSize++;
            }

            for (int j = 1; j < partSize; j++) {
                if (current != null) {
                    current = current.next;
                }
            }

            if (current != null) {
                Node nextPart = current.next;
                current.next = null;
                current = nextPart;
            }
        }

        return result;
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
        Node current = head;

        for (int i = 2; i <= 10; i++) {
            current.next = new Node(i);
            current = current.next;
        }

        int k = 3;

        Node[] parts = splitList(head, k);

        for (int i = 0; i < k; i++) {
            System.out.print("Part " + (i + 1) + ": ");
            printList(parts[i]);
        }
    }
}
