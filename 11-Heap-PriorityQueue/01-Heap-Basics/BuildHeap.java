import java.util.Arrays;

public class BuildHeap {

    static void heapify(int[] arr, int n, int index) {
        int smallest = index;
        int left = 2 * index + 1;
        int right = 2 * index + 2;

        if (left < n && arr[left] < arr[smallest]) {
            smallest = left;
        }

        if (right < n && arr[right] < arr[smallest]) {
            smallest = right;
        }

        if (smallest != index) {
            int temp = arr[index];
            arr[index] = arr[smallest];
            arr[smallest] = temp;

            heapify(arr, n, smallest);
        }
    }

    static void buildMinHeap(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {40, 10, 30, 50, 20, 60, 5};

        System.out.println("Original Array: " + Arrays.toString(arr));

        buildMinHeap(arr);

        System.out.println("Built Min Heap: " + Arrays.toString(arr));
    }
}