public class CountInversions {

    public static long mergeSort(int[] arr, int low, int high) {

        long count = 0;

        if (low < high) {

            int mid = low + (high - low) / 2;

            count += mergeSort(arr, low, mid);
            count += mergeSort(arr, mid + 1, high);

            count += merge(arr, low, mid, high);
        }

        return count;
    }

    public static long merge(int[] arr, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int left = low;
        int right = mid + 1;
        int index = 0;

        long count = 0;

        while (left <= mid && right <= high) {

            if (arr[left] <= arr[right]) {
                temp[index++] = arr[left++];
            } else {
                temp[index++] = arr[right++];

                count += mid - left + 1;
            }
        }

        while (left <= mid) {
            temp[index++] = arr[left++];
        }

        while (right <= high) {
            temp[index++] = arr[right++];
        }

        for (int i = 0; i < temp.length; i++) {
            arr[low + i] = temp[i];
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {5, 3, 2, 4, 1};

        long result = mergeSort(arr, 0, arr.length - 1);

        System.out.println("Total Inversions: " + result);
    }
}