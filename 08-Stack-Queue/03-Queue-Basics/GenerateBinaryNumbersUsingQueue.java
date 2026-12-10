import java.util.LinkedList;
import java.util.Queue;

public class GenerateBinaryNumbersUsingQueue {

    public static void generateBinary(int n) {

        Queue<String> queue = new LinkedList<>();

        queue.offer("1");

        System.out.print("Binary Numbers: ");

        for (int i = 1; i <= n; i++) {

            String current = queue.poll();

            System.out.print(current + " ");

            queue.offer(current + "0");
            queue.offer(current + "1");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int n = 5;

        generateBinary(n);
    }
}