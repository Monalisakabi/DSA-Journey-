import java.util.*;

public class TopKFrequentElements {

    static int[] findTopKFrequent(int[] arr, int k) {

        // Count frequency
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : arr) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // Min Heap based on frequency
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> {
                int comparison = Integer.compare(
                    frequency.get(a), frequency.get(b)
                );

                // Tie-break using smaller element first
                if (comparison == 0) {
                    return Integer.compare(b, a);
                }

                return comparison;
            }
        );

        for (int num : frequency.keySet()) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Store result
        int[] result = new int[k];

        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.poll();
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 2, 3};
        int k = 2;

        int[] result = findTopKFrequent(arr, k);

        System.out.println(
            "Top K Frequent Elements: " + Arrays.toString(result)
        );
    }
}