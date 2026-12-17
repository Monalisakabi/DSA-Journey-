import java.util.*;

public class SlidingWindowMedian {

    private PriorityQueue<Integer> maxHeap;
    private PriorityQueue<Integer> minHeap;

    private Map<Integer, Integer> delayed;

    private int maxHeapSize;
    private int minHeapSize;

    public SlidingWindowMedian() {

        // Max Heap stores the smaller half
        maxHeap = new PriorityQueue<>(
            Collections.reverseOrder()
        );

        // Min Heap stores the larger half
        minHeap = new PriorityQueue<>();

        delayed = new HashMap<>();

        maxHeapSize = 0;
        minHeapSize = 0;
    }

    // Remove elements that are marked for deletion
    private void prune(PriorityQueue<Integer> heap) {

        while (!heap.isEmpty()) {

            int num = heap.peek();

            if (delayed.containsKey(num)) {

                delayed.put(
                    num, delayed.get(num) - 1
                );

                if (delayed.get(num) == 0) {
                    delayed.remove(num);
                }

                heap.poll();

            } else {
                break;
            }
        }
    }

    // Balance the sizes of both heaps
    private void balanceHeaps() {

        if (maxHeapSize > minHeapSize + 1) {

            minHeap.offer(maxHeap.poll());

            maxHeapSize--;
            minHeapSize++;

            prune(maxHeap);

        } else if (maxHeapSize < minHeapSize) {

            maxHeap.offer(minHeap.poll());

            minHeapSize--;
            maxHeapSize++;

            prune(minHeap);
        }
    }

    // Add a new number
    private void addNum(int num) {

        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {

            maxHeap.offer(num);
            maxHeapSize++;

        } else {

            minHeap.offer(num);
            minHeapSize++;
        }

        balanceHeaps();
    }

    // Remove an outgoing number
    private void removeNum(int num) {

        delayed.put(
            num, delayed.getOrDefault(num, 0) + 1
        );

        if (num <= maxHeap.peek()) {

            maxHeapSize--;

            if (num == maxHeap.peek()) {
                prune(maxHeap);
            }

        } else {

            minHeapSize--;

            if (!minHeap.isEmpty() &&
                num == minHeap.peek()) {

                prune(minHeap);
            }
        }

        balanceHeaps();
    }

    // Calculate the current median
    private double findMedian() {

        if (maxHeapSize > minHeapSize) {
            return maxHeap.peek();
        }

        return ((double) maxHeap.peek()
                + minHeap.peek()) / 2.0;
    }

    // Calculate medians for all sliding windows
    public static double[] medianSlidingWindow(
            int[] nums, int k) {

        SlidingWindowMedian solver =
            new SlidingWindowMedian();

        double[] result = new double[nums.length - k + 1];

        // Add the first window
        for (int i = 0; i < k; i++) {
            solver.addNum(nums[i]);
        }

        result[0] = solver.findMedian();

        // Slide the window
        for (int i = k; i < nums.length; i++) {

            // Remove the outgoing element
            solver.removeNum(nums[i - k]);

            // Add the incoming element
            solver.addNum(nums[i]);

            result[i - k + 1] = solver.findMedian();
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {
            1, 3, -1, -3, 5, 3, 6, 7
        };

        int k = 3;

        double[] result =
            medianSlidingWindow(nums, k);

        System.out.println("Sliding Window Medians:");

        System.out.println(Arrays.toString(result));
    }
}