import java.util.*;

public class FindKPairsWithSmallestSums {

    static class Node {
        int i;
        int j;
        int sum;

        Node(int i, int j, int sum) {
            this.i = i;
            this.j = j;
            this.sum = sum;
        }
    }

    public static List<List<Integer>> kSmallestPairs(
            int[] nums1, int[] nums2, int k) {

        List<List<Integer>> result = new ArrayList<>();

        if (nums1.length == 0 || nums2.length == 0 || k == 0) {
            return result;
        }

        // Min Heap based on pair sum
        PriorityQueue<Node> minHeap =
            new PriorityQueue<>(
                Comparator.comparingInt(node -> node.sum)
            );

        // Insert the first pair from each selected row
        for (int i = 0; i < Math.min(k, nums1.length); i++) {

            minHeap.offer(
                new Node(i, 0, nums1[i] + nums2[0])
            );
        }

        while (!minHeap.isEmpty() && result.size() < k) {

            Node current = minHeap.poll();

            // Add the smallest pair
            result.add(Arrays.asList(
                nums1[current.i],
                nums2[current.j]
            ));

            // Move to the next element in nums2
            int nextJ = current.j + 1;

            if (nextJ < nums2.length) {

                minHeap.offer(
                    new Node(
                        current.i,
                        nextJ,
                        nums1[current.i] + nums2[nextJ]
                    )
                );
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 7, 11};
        int[] nums2 = {2, 4, 6};

        int k = 3;

        List<List<Integer>> result =
            kSmallestPairs(nums1, nums2, k);

        System.out.println("K Smallest Pairs:");

        for (List<Integer> pair : result) {
            System.out.println(pair);
        }
    }
}