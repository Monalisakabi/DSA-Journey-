import java.util.*;

public class HandOfStraights {

    public static boolean isNStraightHand(int[] hand, int groupSize) {

        if (hand.length % groupSize != 0) {
            return false;
        }

        // Count frequency of each card
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int card : hand) {
            map.put(card, map.getOrDefault(card, 0) + 1);
        }

        // Process cards in sorted order
        while (!map.isEmpty()) {

            int firstCard = map.firstKey();

            // Create a consecutive group
            for (int i = 0; i < groupSize; i++) {

                int currentCard = firstCard + i;

                if (!map.containsKey(currentCard)) {
                    return false;
                }

                int count = map.get(currentCard);

                if (count == 1) {
                    map.remove(currentCard);
                } else {
                    map.put(currentCard, count - 1);
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] hand = {
            1, 2, 3, 6, 2, 3, 4, 7, 8
        };

        int groupSize = 3;

        System.out.println(
            "Can form consecutive groups: " +
            isNStraightHand(hand, groupSize)
        );
    }
}