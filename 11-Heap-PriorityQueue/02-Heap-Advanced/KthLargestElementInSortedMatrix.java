import java.util.*;

public class KthLargestElementInSortedMatrix {

    public static int kthLargest(int[][] matrix, int k) {

        int n = matrix.length;

        // Min Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                pq.offer(matrix[i][j]);

                // Keep only the k largest elements
                if (pq.size() > k) {
                    pq.poll();
                }
            }
        }

        return pq.peek();
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 5, 9},
            {10, 11, 13},
            {12, 13, 15}
        };

        int k = 3;

        System.out.println(
            k + "rd largest element: " +
            kthLargest(matrix, k)
        );
    }
}