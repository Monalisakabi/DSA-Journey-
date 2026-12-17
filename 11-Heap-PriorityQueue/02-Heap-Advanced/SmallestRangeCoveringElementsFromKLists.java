import java.util.*;

public class SmallestRangeCoveringElementsFromKLists {

    static class Node {
        int value;
        int listIndex;
        int elementIndex;

        Node(int value, int listIndex, int elementIndex) {
            this.value = value;
            this.listIndex = listIndex;
            this.elementIndex = elementIndex;
        }
    }

    public static int[] smallestRange(List<List<Integer>> lists) {

        PriorityQueue<Node> minHeap = new PriorityQueue<>(
            Comparator.comparingInt(node -> node.value)
        );

        int currentMax = Integer.MIN_VALUE;

        // Insert the first element from every list
        for (int i = 0; i < lists.size(); i++) {

            int value = lists.get(i).get(0);

            minHeap.offer(new Node(value, i, 0));

            currentMax = Math.max(currentMax, value);
        }

        int rangeStart = 0;
        int rangeEnd = Integer.MAX_VALUE;

        while (minHeap.size() == lists.size()) {

            Node current = minHeap.poll();

            int currentMin = current.value;

            // Update the smallest range
            if (currentMax - currentMin < rangeEnd - rangeStart) {

                rangeStart = currentMin;
                rangeEnd = currentMax;
            }

            int nextIndex = current.elementIndex + 1;
            int listIndex = current.listIndex;

            // Stop if one list is exhausted
            if (nextIndex >= lists.get(listIndex).size()) {
                break;
            }

            int nextValue = lists.get(listIndex).get(nextIndex);

            minHeap.offer(
                new Node(nextValue, listIndex, nextIndex)
            );

            currentMax = Math.max(currentMax, nextValue);
        }

        return new int[]{rangeStart, rangeEnd};
    }

    public static void main(String[] args) {

        List<List<Integer>> lists = new ArrayList<>();

        lists.add(Arrays.asList(4, 10, 15, 24, 26));
        lists.add(Arrays.asList(0, 9, 12, 20));
        lists.add(Arrays.asList(5, 18, 22, 30));

        int[] result = smallestRange(lists);

        System.out.println("Smallest Range: [" +
            result[0] + ", " + result[1] + "]");
    }
}