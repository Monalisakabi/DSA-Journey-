import java.util.*;

public class VerticalOrderTraversal {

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

    static List<List<Integer>> verticalTraversal(Node root) {

        TreeMap<Integer, List<Integer>> map = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();

        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {

            Pair current = queue.poll();
            Node node = current.node;
            int column = current.column;

            map.putIfAbsent(column, new ArrayList<>());
            map.get(column).add(node.data);

            if (node.left != null) {
                queue.add(new Pair(node.left, column - 1));
            }

            if (node.right != null) {
                queue.add(new Pair(node.right, column + 1));
            }
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println("Vertical Order Traversal: "
                + verticalTraversal(root));
    }
}
