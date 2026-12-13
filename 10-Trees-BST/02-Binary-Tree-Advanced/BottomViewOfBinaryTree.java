import java.util.*;

public class BottomViewOfBinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static class Pair {
        Node node;
        int column;

        Pair(Node node, int column) {
            this.node = node;
            this.column = column;
        }
    }

    static List<Integer> bottomView(Node root) {

        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();

        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {

            Pair current = queue.poll();

            Node node = current.node;
            int column = current.column;

            // Overwrite to keep the last node at each column
            map.put(column, node.data);

            if (node.left != null) {
                queue.add(new Pair(node.left, column - 1));
            }

            if (node.right != null) {
                queue.add(new Pair(node.right, column + 1));
            }
        }

        result.addAll(map.values());

        return result;
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println("Bottom View: " + bottomView(root));
    }
}