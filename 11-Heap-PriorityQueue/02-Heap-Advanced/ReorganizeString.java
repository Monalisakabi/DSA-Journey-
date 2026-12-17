import java.util.*;

public class ReorganizeString {

    public static String reorganize(String s) {

        // Count character frequencies
        Map<Character, Integer> frequency = new HashMap<>();

        for (char ch : s.toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        // Max Heap based on frequency
        PriorityQueue<Character> maxHeap = new PriorityQueue<>(
            (a, b) -> frequency.get(b) - frequency.get(a)
        );

        maxHeap.addAll(frequency.keySet());

        StringBuilder result = new StringBuilder();

        char previous = '\0';
        int previousFrequency = 0;

        while (!maxHeap.isEmpty()) {

            char current = maxHeap.poll();

            result.append(current);

            // Reinsert the previous character if it has remaining frequency
            if (previousFrequency > 0) {
                frequency.put(previous, previousFrequency);
                maxHeap.offer(previous);
            }

            // Decrease current character frequency
            previousFrequency = frequency.get(current) - 1;
            frequency.put(current, previousFrequency);

            previous = current;
        }

        // Check whether all characters were used
        if (result.length() != s.length()) {
            return "";
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String input = "aaabbc";

        String result = reorganize(input);

        System.out.println("Original String: " + input);
        System.out.println("Reorganized String: " + result);
    }
}