public class KokoEatingBananas {

    public static int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;

        // Find maximum pile
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        int answer = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long hours = 0;

            // Calculate hours required
            for (int pile : piles) {
                hours += (pile + (long) mid - 1) / mid;
            }

            if (hours <= h) {
                answer = mid;
                high = mid - 1; // Try slower speed
            } else {
                low = mid + 1; // Need faster speed
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] piles = {3, 6, 7, 11};
        int h = 8;

        System.out.println("Minimum eating speed: " + minEatingSpeed(piles, h));
    }
}