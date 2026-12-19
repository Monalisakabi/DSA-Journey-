import java.util.Arrays;

public class MaximumUnitsOnATruck {

    public static int maximumUnits(int[][] boxTypes, int truckSize) {

        // Sort by units per box in descending order
        Arrays.sort(boxTypes, (a, b) ->
                Integer.compare(b[1], a[1]));

        int totalUnits = 0;

        for (int[] box : boxTypes) {

            int boxesToLoad = Math.min(box[0], truckSize);

            totalUnits += boxesToLoad * box[1];

            truckSize -= boxesToLoad;

            if (truckSize == 0) {
                break;
            }
        }

        return totalUnits;
    }

    public static void main(String[] args) {

        int[][] boxTypes = {
            {1, 3},
            {2, 2},
            {3, 1}
        };

        int truckSize = 4;

        System.out.println("Maximum Units: "
                + maximumUnits(boxTypes, truckSize));
    }
}