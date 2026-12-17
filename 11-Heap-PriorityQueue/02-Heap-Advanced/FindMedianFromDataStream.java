import java.util.*;

public class FindMedianFromDataStream {

    private PriorityQueue<Integer> maxHeap;
    private PriorityQueue<Integer> minHeap;

    public FindMedianFromDataStream() {

        // Stores the smaller half
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        // Stores the larger half
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {

        // Add number to max heap first
        maxHeap.offer(num);

        // Move the largest element of max heap to min heap
        minHeap.offer(maxHeap.poll());

        // Balance both heaps
        if (maxHeap.size() < minHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {

        // Odd number of elements
        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }

        // Even number of elements
        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }

    public static void main(String[] args) {

        FindMedianFromDataStream stream =
            new FindMedianFromDataStream();

        stream.addNum(10);
        stream.addNum(20);

        System.out.println("Median: " + stream.findMedian());

        stream.addNum(30);

        System.out.println("Median: " + stream.findMedian());
    }
}