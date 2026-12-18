import java.util.Arrays;
import java.util.Comparator;

public class NonOverlappingIntervals {

    public static int eraseOverlapIntervals(int[][] intervals) {

        if (intervals.length == 0) {
            return 0;
        }

        // Sort intervals by ending time
        Arrays.sort(intervals,
                Comparator.comparingInt(a -> a[1]));

        int removed = 0;
        int lastEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] < lastEnd) {

                // Overlapping interval
                removed++;

            } else {

                // Non-overlapping interval
                lastEnd = intervals[i][1];
            }
        }

        return removed;
    }

    public static void main(String[] args) {

        int[][] intervals = {
            {1, 2},
            {2, 3},
            {3, 4},
            {1, 3}
        };

        System.out.println(
                "Minimum intervals to remove: "
                        + eraseOverlapIntervals(intervals)
        );
    }
}