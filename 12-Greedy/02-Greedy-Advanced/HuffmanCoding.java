import java.util.PriorityQueue;

public class HuffmanCoding {

    static class Node {
        char ch;
        int frequency;
        Node left;
        Node right;

        Node(char ch, int frequency) {
            this.ch = ch;
            this.frequency = frequency;
        }
    }

    public static Node buildHuffmanTree(char[] chars, int[] frequencies) {

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.frequency, b.frequency)
        );

        for (int i = 0; i < chars.length; i++) {
            pq.offer(new Node(chars[i], frequencies[i]));
        }

        while (pq.size() > 1) {

            Node left = pq.poll();
            Node right = pq.poll();

            Node parent = new Node(
                '\0',
                left.frequency + right.frequency
            );

            parent.left = left;
            parent.right = right;

            pq.offer(parent);
        }

        return pq.poll();
    }

    public static void printCodes(Node root, String code) {

        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " : " + code);
            return;
        }

        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {

        char[] chars = {'a', 'b', 'c', 'd', 'e', 'f'};
        int[] frequencies = {5, 9, 12, 13, 16, 45};

        Node root = buildHuffmanTree(chars, frequencies);

        System.out.println("Huffman Codes:");

        printCodes(root, "");
    }
}