import java.util.PriorityQueue;

public class KthLargestElementInStream {

    static class KthLargest {
        private PriorityQueue<Integer> minHeap;
        private int k;

        KthLargest(int k, int[] nums) {
            this.k = k;
            minHeap = new PriorityQueue<>();

            for (int num : nums) {
                add(num);
            }
        }

        public int add(int value) {
            minHeap.offer(value);

            if (minHeap.size() > k) {
                minHeap.poll();
            }

            if (minHeap.size() < k) {
                return -1;
            }

            return minHeap.peek();
        }
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 8, 2};

        KthLargest kthLargest = new KthLargest(3, nums);

        System.out.println(kthLargest.add(3));
        System.out.println(kthLargest.add(5));
        System.out.println(kthLargest.add(10));
        System.out.println(kthLargest.add(9));
        System.out.println(kthLargest.add(4));
    }
}