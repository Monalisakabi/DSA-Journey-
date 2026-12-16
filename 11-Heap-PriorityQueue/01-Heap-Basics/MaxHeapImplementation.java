import java.util.ArrayList;

class MaxHeap {
    private ArrayList<Integer> heap = new ArrayList<>();

    // Insert element into Max Heap
    public void insert(int value) {
        heap.add(value);

        int index = heap.size() - 1;

        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap.get(parent) < heap.get(index)) {
                int temp = heap.get(parent);
                heap.set(parent, heap.get(index));
                heap.set(index, temp);

                index = parent;
            } else {
                break;
            }
        }
    }

    // Get maximum element
    public int getMax() {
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

public class MaxHeapImplementation {
    public static void main(String[] args) {
        MaxHeap maxHeap = new MaxHeap();

        maxHeap.insert(40);
        maxHeap.insert(20);
        maxHeap.insert(50);
        maxHeap.insert(10);
        maxHeap.insert(30);

        System.out.println("Max Heap:");
        maxHeap.display();

        System.out.println("Maximum Element: " + maxHeap.getMax());
    }
}