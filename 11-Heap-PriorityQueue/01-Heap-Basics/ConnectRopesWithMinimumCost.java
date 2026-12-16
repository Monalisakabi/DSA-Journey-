import java.util.PriorityQueue;

public class ConnectRopesWithMinimumCost {

    static int minimumCost(int[] ropes) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Add all ropes to Min Heap
        for (int rope : ropes) {
            minHeap.offer(rope);
        }

        int totalCost = 0;

        while (minHeap.size() > 1) {
            int first = minHeap.poll();
            int second = minHeap.poll();

            int cost = first + second;

            totalCost += cost;

            minHeap.offer(cost);
        }

        return totalCost;
    }

    public static void main(String[] args) {
        int[] ropes = {4, 3, 2, 6};

        System.out.println(
            "Minimum Cost: " + minimumCost(ropes)
        );
    }
}