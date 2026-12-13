public class LowestCommonAncestor {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node findLCA(Node root, int n1, int n2) {

        if (root == null) {
            return null;
        }

        // If current node matches either target
        if (root.data == n1 || root.data == n2) {
            return root;
        }

        Node left = findLCA(root.left, n1, n2);
        Node right = findLCA(root.right, n1, n2);

        // Targets found in different subtrees
        if (left != null && right != null) {
            return root;
        }

        return (left != null) ? left : right;
    }

    public static void main(String[] args) {

        Node root = new Node(3);

        root.left = new Node(5);
        root.right = new Node(1);

        root.left.left = new Node(6);
        root.left.right = new Node(2);

        root.right.left = new Node(0);
        root.right.right = new Node(8);

        int n1 = 5;
        int n2 = 1;

        Node lca = findLCA(root, n1, n2);

        if (lca != null) {
            System.out.println("Lowest Common Ancestor: " + lca.data);
        } else {
            System.out.println("LCA not found");
        }
    }
}