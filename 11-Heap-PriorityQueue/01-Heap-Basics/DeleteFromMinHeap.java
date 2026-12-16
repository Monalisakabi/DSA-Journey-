import java.util.ArrayList;

public class DeleteFromMinHeap {

    static void deleteMin(ArrayList<Integer> heap) {
        if (heap.isEmpty()) {
            System.out.println("Heap is empty!");
            return;
        }

        // Remove the last element
        int lastElement = heap.remove(heap.size() - 1);

        if (heap.isEmpty()) {
            return;
        }

        // Replace root with last element
        heap.set(0, lastElement);

        // Heapify Down
        int index = 0;
        int size = heap.size();

        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && heap.get(left) < heap.get(smallest)) {
                smallest = left;
            }

            if (right < size && heap.get(right) < heap.get(smallest)) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            int temp = heap.get(index);
            heap.set(index, heap.get(smallest));
            heap.set(smallest, temp);

            index = smallest;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> heap = new ArrayList<>();

        heap.add(10);
        heap.add(20);
        heap.add(15);
        heap.add(40);
        heap.add(50);
        heap.add(30);

        System.out.println("Before Deletion: " + heap);

        deleteMin(heap);

        System.out.println("After Deletion: " + heap);
    }
}