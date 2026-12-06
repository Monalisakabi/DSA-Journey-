public class FindIntersectionOfTwoLinkedLists {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node findIntersection(Node headA, Node headB) {

        Node p1 = headA;
        Node p2 = headB;

        while (p1 != p2) {

            p1 = (p1 == null) ? headB : p1.next;
            p2 = (p2 == null) ? headA : p2.next;
        }

        return p1;
    }

    public static void main(String[] args) {

        // Common part
        Node common = new Node(8);
        common.next = new Node(9);
        common.next.next = new Node(10);

        // First list: 1 -> 2 -> 8 -> 9 -> 10
        Node headA = new Node(1);
        headA.next = new Node(2);
        headA.next.next = common;

        // Second list: 4 -> 5 -> 8 -> 9 -> 10
        Node headB = new Node(4);
        headB.next = new Node(5);
        headB.next.next = common;

        Node intersection = findIntersection(headA, headB);

        if (intersection != null) {
            System.out.println("Intersection found at: " + intersection.data);
        } else {
            System.out.println("No intersection found.");
        }
    }
}
