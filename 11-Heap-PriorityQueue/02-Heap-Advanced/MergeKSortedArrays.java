import java.util.*;

public class MergeKSortedArrays {

    static class Node {
        int value;
        int arrayIndex;
        int elementIndex;

        Node(int value, int arrayIndex, int elementIndex) {
            this.value = value;
            this.arrayIndex = arrayIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static List<Integer> mergeArrays(int[][] arrays) {

        PriorityQueue<Node> pq =
            new PriorityQueue<>(
                Comparator.comparingInt(node -> node.value)
            );

        List<Integer> result = new ArrayList<>();

        // Insert the first element of every array
        for (int i = 0; i < arrays.length; i++) {

            if (arrays[i].length > 0) {
                pq.offer(new Node(arrays[i][0], i, 0));
            }
        }

        // Process elements using Min Heap
        while (!pq.isEmpty()) {

            Node current = pq.poll();

            result.add(current.value);

            int nextIndex = current.elementIndex + 1;
            int arrayIndex = current.arrayIndex;

            // Insert the next element from the same array
            if (nextIndex < arrays[arrayIndex].length) {

                pq.offer(new Node(
                    arrays[arrayIndex][nextIndex],
                    arrayIndex,
                    nextIndex
                ));
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[][] arrays = {
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9}
        };

        List<Integer> result = mergeArrays(arrays);

        System.out.println("Merged Sorted Array:");
        System.out.println(result);
    }
}