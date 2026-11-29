public class PeakElement {

    public static int findPeak(int[] arr) {
        int low = 0;
        int high = arr.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < arr[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1};

        int index = findPeak(arr);

        System.out.println("Peak element: " + arr[index]);
        System.out.println("Peak index: " + index);
    }
}