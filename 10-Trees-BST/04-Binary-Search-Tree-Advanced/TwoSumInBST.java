import java.util.ArrayList;
import java.util.List;

public class TwoSumInBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static void inorder(Node root, List<Integer> values) {
        if (root == null) {
            return;
        }

        inorder(root.left, values);
        values.add(root.data);
        inorder(root.right, values);
    }

    static boolean findTarget(Node root, int target) {

        List<Integer> values = new ArrayList<>();

        inorder(root, values);

        int left = 0;
        int right = values.size() - 1;

        while (left < right) {

            int sum = values.get(left) + values.get(right);

            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        int target = 100;

        System.out.println("Target: " + target);
        System.out.println("Pair Exists: " + findTarget(root, target));
    }
}
