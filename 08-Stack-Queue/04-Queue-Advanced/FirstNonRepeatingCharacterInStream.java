import java.util.LinkedList;
import java.util.Queue;

public class FirstNonRepeatingCharacterInStream {

    public static void findFirstNonRepeating(String stream) {

        int[] frequency = new int[26];
        Queue<Character> queue = new LinkedList<>();

        for (char ch : stream.toCharArray()) {

            frequency[ch - 'a']++;
            queue.add(ch);

            while (!queue.isEmpty() &&
                   frequency[queue.peek() - 'a'] > 1) {
                queue.remove();
            }

            if (queue.isEmpty()) {
                System.out.print("-1 ");
            } else {
                System.out.print(queue.peek() + " ");
            }
        }
    }

    public static void main(String[] args) {

        String stream = "aabc";

        System.out.println("Input: " + stream);
        System.out.print("First non-repeating characters: ");

        findFirstNonRepeating(stream);
    }
}
