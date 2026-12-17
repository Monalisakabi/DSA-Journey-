import java.util.*;

public class TaskScheduler {

    public static int leastInterval(char[] tasks, int n) {

        int[] frequency = new int[26];

        // Count task frequencies
        for (char task : tasks) {
            frequency[task - 'A']++;
        }

        // Max Heap
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int count : frequency) {
            if (count > 0) {
                maxHeap.offer(count);
            }
        }

        int intervals = 0;

        while (!maxHeap.isEmpty()) {

            List<Integer> remainingTasks = new ArrayList<>();

            int cycle = n + 1;

            // Execute tasks during one cycle
            while (cycle > 0 && !maxHeap.isEmpty()) {

                int current = maxHeap.poll();

                if (current > 1) {
                    remainingTasks.add(current - 1);
                }

                intervals++;
                cycle--;
            }

            // Add remaining tasks back to heap
            for (int count : remainingTasks) {
                maxHeap.offer(count);
            }

            // Count idle intervals only if tasks remain
            if (!maxHeap.isEmpty()) {
                intervals += cycle;
            }
        }

        return intervals;
    }

    public static void main(String[] args) {

        char[] tasks = {
            'A', 'A', 'A',
            'B', 'B', 'B'
        };

        int n = 2;

        System.out.println(
            "Minimum Intervals: " +
            leastInterval(tasks, n)
        );
    }
}