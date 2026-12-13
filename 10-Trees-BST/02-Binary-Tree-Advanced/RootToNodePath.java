import java.util.*;

public class RootToNodePath {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean findPath(Node root, int target, List<Integer> path) {

        if (root == null) {
            return false;
        }

        path.add(root.data);

        if (root.data == target) {
            return true;
        }

        if (findPath(root.left, target, path) ||
            findPath(root.right, target, path)) {
            return true;
        }

        // Backtrack if target is not found
        path.remove(path.size() - 1);

        return false;
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        List<Integer> path = new ArrayList<>();

        int target = 5;

        if (findPath(root, target, path)) {
            System.out.println("Root to Node Path: " + path);
        } else {
            System.out.println("Node not found");
        }
    }
}