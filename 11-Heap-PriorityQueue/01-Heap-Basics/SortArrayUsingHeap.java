import java.util.PriorityQueue;
import java.util.Arrays;

public class SortArrayUsingHeap {

    static void heapSort(int[] arr) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Insert all elements into Min Heap
        for (int num : arr) {
            minHeap.offer(num);
        }

        // Extract elements in sorted order
        int index = 0;

        while (!minHeap.isEmpty()) {
            arr[index++] = minHeap.poll();
        }
    }

    public static void main(String[] args) {
        int[] arr = {40, 10, 30, 50, 20};

        System.out.println("Original Array: " + Arrays.toString(arr));

        heapSort(arr);

        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }
}