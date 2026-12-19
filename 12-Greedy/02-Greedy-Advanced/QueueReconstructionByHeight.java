import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class QueueReconstructionByHeight {

    public static int[][] reconstructQueue(int[][] people) {

        // Sort by height descending.
        // For equal heights, sort by k ascending.
        Arrays.sort(people, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(b[0], a[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        List<int[]> queue = new ArrayList<>();

        for (int[] person : people) {
            queue.add(person[1], person);
        }

        return queue.toArray(new int[people.length][]);
    }

    public static void main(String[] args) {

        int[][] people = {
            {7, 0},
            {4, 4},
            {7, 1},
            {5, 0},
            {6, 1},
            {5, 2}
        };

        int[][] result = reconstructQueue(people);

        System.out.println("Reconstructed Queue:");

        for (int[] person : result) {
            System.out.println(Arrays.toString(person));
        }
    }
}