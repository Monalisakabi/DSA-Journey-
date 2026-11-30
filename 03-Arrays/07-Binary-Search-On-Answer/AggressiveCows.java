import java.util.Arrays;

public class AggressiveCows {

    public static boolean canPlaceCows(int[] stalls, int cows, int distance) {
        int count = 1;
        int lastPosition = stalls[0];

        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - lastPosition >= distance) {
                count++;
                lastPosition = stalls[i];

                if (count >= cows) {
                    return true;
                }
            }
        }

        return false;
    }

    public static int aggressiveCows(int[] stalls, int cows) {
        Arrays.sort(stalls);

        int low = 1;
        int high = stalls[stalls.length - 1] - stalls[0];
        int answer = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canPlaceCows(stalls, cows, mid)) {
                answer = mid;
                low = mid + 1; // Try larger distance
            } else {
                high = mid - 1; // Try smaller distance
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] stalls = {1, 2, 8, 4, 9};
        int cows = 3;

        System.out.println("Maximum minimum distance: " + aggressiveCows(stalls, cows));
    }
}