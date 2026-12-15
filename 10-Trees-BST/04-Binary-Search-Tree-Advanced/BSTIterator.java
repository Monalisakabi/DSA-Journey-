import java.util.Stack;

public class BSTIterator {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    private Stack<Node> stack = new Stack<>();

    BSTIterator(Node root) {
        pushLeft(root);
    }

    private void pushLeft(Node root) {
        while (root != null) {
            stack.push(root);
            root = root.left;
        }
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    public int next() {
        Node current = stack.pop();

        if (current.right != null) {
            pushLeft(current.right);
        }

        return current.data;
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        BSTIterator iterator = new BSTIterator(root);

        System.out.print("BST Elements: ");

        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
    }
}
