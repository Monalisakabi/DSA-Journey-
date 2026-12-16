import java.util.ArrayList;

class MinHeap {
    private ArrayList<Integer> heap = new ArrayList<>();

    // Insert an element into Min Heap
    public void insert(int value) {
        heap.add(value);

        int index = heap.size() - 1;

        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap.get(parent) > heap.get(index)) {
                int temp = heap.get(parent);
                heap.set(parent, heap.get(index));
                heap.set(index, temp);

                index = parent;
            } else {
                break;
            }
        }
    }

    // Get minimum element
    public int getMin() {
        if (heap.isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }

        return heap.get(0);
    }

    // Display heap
    public void display() {
        System.out.println(heap);
    }
}

public class MinHeapImplementation {
    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap();

        minHeap.insert(40);
        minHeap.insert(20);
        minHeap.insert(10);
        minHeap.insert(50);
        minHeap.insert(30);

        System.out.println("Min Heap:");
        minHeap.display();

        System.out.println("Minimum Element: " + minHeap.getMin());
    }
}
