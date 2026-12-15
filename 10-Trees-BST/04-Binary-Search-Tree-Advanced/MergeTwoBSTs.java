import java.util.ArrayList;
import java.util.List;

public class MergeTwoBSTs {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static void inorder(Node root, List<Integer> list) {
        if (root == null) {
            return;
        }

        inorder(root.left, list);
        list.add(root.data);
        inorder(root.right, list);
    }

    static List<Integer> mergeBSTs(Node root1, Node root2) {

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        List<Integer> result = new ArrayList<>();

        inorder(root1, list1);
        inorder(root2, list2);

        int i = 0, j = 0;

        while (i < list1.size() && j < list2.size()) {

            if (list1.get(i) <= list2.get(j)) {
                result.add(list1.get(i++));
            } else {
                result.add(list2.get(j++));
            }
        }

        while (i < list1.size()) {
            result.add(list1.get(i++));
        }

        while (j < list2.size()) {
            result.add(list2.get(j++));
        }

        return result;
    }

    public static void main(String[] args) {

        Node root1 = new Node(30);
        root1.left = new Node(20);
        root1.right = new Node(40);

        Node root2 = new Node(35);
        root2.left = new Node(25);
        root2.right = new Node(45);

        List<Integer> result = mergeBSTs(root1, root2);

        System.out.println("Merged BST Elements: " + result);
    }
}
