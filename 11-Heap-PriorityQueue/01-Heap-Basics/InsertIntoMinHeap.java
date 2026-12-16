import java.util.ArrayList;

public class InsertIntoMinHeap {

    static void insert(ArrayList<Integer> heap, int value) {
        heap.add(value);

        int index = heap.size() - 1;

        // Heapify Up
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap.get(index) < heap.get(parent)) {
                int temp = heap.get(index);
                heap.set(index, heap.get(parent));
                heap.set(parent, temp);

                index = parent;
            } else {
                break;
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> heap = new ArrayList<>();

        heap.add(10);
        heap.add(20);
        heap.add(15);
        heap.add(40);
        heap.add(50);

        System.out.println("Before Insertion: " + heap);

        insert(heap, 5);

        System.out.println("After Insertion: " + heap);
    }
}