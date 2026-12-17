import java.util.*;

public class IPO {

    static class Project {
        int capital;
        int profit;

        Project(int capital, int profit) {
            this.capital = capital;
            this.profit = profit;
        }
    }

    public static int findMaximizedCapital(
            int k, int w, int[] profits, int[] capital) {

        int n = profits.length;

        // Store projects with their required capital
        Project[] projects = new Project[n];

        for (int i = 0; i < n; i++) {
            projects[i] = new Project(capital[i], profits[i]);
        }

        // Sort projects by required capital
        Arrays.sort(projects,
            Comparator.comparingInt(project -> project.capital));

        // Max Heap based on project profit
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        int index = 0;

        // Select at most k projects
        for (int i = 0; i < k; i++) {

            // Add all affordable projects
            while (index < n &&
                   projects[index].capital <= w) {

                maxHeap.offer(projects[index].profit);
                index++;
            }

            // No more affordable projects
            if (maxHeap.isEmpty()) {
                break;
            }

            // Choose the project with maximum profit
            w += maxHeap.poll();
        }

        return w;
    }

    public static void main(String[] args) {

        int k = 2;
        int w = 0;

        int[] profits = {1, 2, 3};
        int[] capital = {0, 1, 1};

        int result = findMaximizedCapital(
            k, w, profits, capital
        );

        System.out.println("Maximum Capital: " + result);
    }
}