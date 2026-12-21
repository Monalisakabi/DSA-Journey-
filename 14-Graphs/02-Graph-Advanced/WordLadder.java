import java.util.*;

public class WordLadder {

    public static int ladderLength(
            String beginWord,
            String endWord,
            List<String> wordList) {

        Set<String> wordSet = new HashSet<>(wordList);

        if (!wordSet.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();

        queue.offer(beginWord);

        Set<String> visited = new HashSet<>();
        visited.add(beginWord);

        int level = 1;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String word = queue.poll();

                if (word.equals(endWord)) {
                    return level;
                }

                char[] characters = word.toCharArray();

                for (int j = 0; j < characters.length; j++) {

                    char original = characters[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        characters[j] = ch;

                        String newWord = new String(characters);

                        if (wordSet.contains(newWord)
                                && !visited.contains(newWord)) {

                            visited.add(newWord);
                            queue.offer(newWord);
                        }
                    }

                    characters[j] = original;
                }
            }

            level++;
        }

        return 0;
    }

    public static void main(String[] args) {

        String beginWord = "hit";
        String endWord = "cog";

        List<String> wordList = Arrays.asList(
                "hot", "dot", "dog", "lot", "log", "cog"
        );

        int result = ladderLength(
                beginWord, endWord, wordList
        );

        System.out.println("Shortest Transformation Length: " + result);
    }
}