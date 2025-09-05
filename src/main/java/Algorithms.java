import java.util.Arrays;

public class Algorithms {

    public static int[] insertionSort(int[] arr) {
        int[] a = Arrays.copyOf(arr, arr.length);
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
        return a;
    }

    public static int[] mergeSort(int[] arr) {
        if (arr.length <= 1) return arr;
        int mid = arr.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
        return merge(left, right);
    }

    private static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) result[k++] = left[i++];
            else result[k++] = right[j++];
        }
        while (i < left.length) result[k++] = left[i++];
        while (j < right.length) result[k++] = right[j++];
        return result;
    }

    public static int recursiveBinarySearch(int[] arr, int target) {
        return helper(arr, target, 0, arr.length - 1);
    }

    private static int helper(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = (low + high) / 2;
        if (arr[mid] == target) return mid;
        else if (arr[mid] < target) return helper(arr, target, mid + 1, high);
        else return helper(arr, target, low, mid - 1);
    }

    public static int maxDivideConquer(int[] arr) {
        if (arr.length == 1) return arr[0];
        int mid = arr.length / 2;
        int leftMax = maxDivideConquer(Arrays.copyOfRange(arr, 0, mid));
        int rightMax = maxDivideConquer(Arrays.copyOfRange(arr, mid, arr.length));
        return Math.max(leftMax, rightMax);
    }
}
