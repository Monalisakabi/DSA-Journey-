import java.util.Arrays;

public class HeapifyArray {

    static void heapify(int[] arr, int n, int index) {
        int smallest = index;
        int left = 2 * index + 1;
        int right = 2 * index + 2;

        // Check left child
        if (left < n && arr[left] < arr[smallest]) {
            smallest = left;
        }

        // Check right child
        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }

        // Swap and continue heapifying
        if (smallest != index) {
            int temp = arr[index];
            arr[index] = arr[smallest];
            arr[smallest] = temp;

            heapify(arr, n, smallest);
        }
    }

    static void convertToMinHeap(int[] arr) {
        int n = arr.length;

        // Start from last non-leaf node
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {40, 10, 30, 50, 20, 60};

        System.out.println("Original Array: " + Arrays.toString(arr));

        convertToMinHeap(arr);

        System.out.println("Min Heap: " + Arrays.toString(arr));
    }
}