import java.util.Arrays;
import java.util.Comparator;

public class JobSequencingProblem {

    static class Job {
        int id;
        int deadline;
        int profit;

        Job(int id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void jobScheduling(Job[] jobs) {

        // Sort jobs by profit in descending order
        Arrays.sort(jobs,
                Comparator.comparingInt((Job job) -> job.profit)
                        .reversed());

        int maxDeadline = 0;

        for (Job job : jobs) {
            maxDeadline = Math.max(maxDeadline, job.deadline);
        }

        int[] slots = new int[maxDeadline + 1];

        Arrays.fill(slots, -1);

        int count = 0;
        int totalProfit = 0;

        for (Job job : jobs) {

            // Find the latest available slot
            for (int j = job.deadline; j >= 1; j--) {

                if (slots[j] == -1) {

                    slots[j] = job.id;
                    count++;
                    totalProfit += job.profit;

                    break;
                }
            }
        }

        System.out.println("Jobs completed: " + count);
        System.out.println("Maximum profit: " + totalProfit);

        System.out.print("Selected jobs: ");

        for (int i = 1; i <= maxDeadline; i++) {
            if (slots[i] != -1) {
                System.out.print("J" + slots[i] + " ");
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Job[] jobs = {
            new Job(1, 2, 100),
            new Job(2, 1, 19),
            new Job(3, 2, 27),
            new Job(4, 1, 25),
            new Job(5, 3, 15)
        };

        jobScheduling(jobs);
    }
}