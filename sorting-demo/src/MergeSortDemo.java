import java.util.Arrays;

public class MergeSortDemo {
    public static void main(String[] args) {
        int[] arr = {9, 2, 3, 1, 0, 4, 2};
        System.out.println("Before Sorting " + Arrays.toString(arr));
        new MergeSortDemo().mergeSort(arr, 0, arr.length - 1);
        System.out.println("After Sorting " + Arrays.toString(arr));

    }

    private void mergeSort(int[] arr, int start, int end) {
        // Base case: if array has 0 or 1 element, it's already sorted
        if (start < end) {
            // Find the middle point to divide the array into two halves
            int mid = start + (end - start) / 2;
            // Recursively sort the left half [start...mid]
            mergeSort(arr, start, mid);
            // Recursively sort the right half [mid+1...end]
            mergeSort(arr, mid + 1, end);
            // Merge the two sorted halves
            merge(arr, start, mid, end);
        }
    }

    private void merge(int[] arr, int start, int mid, int end) {
        // Calculate sizes of left and right subarrays
        int l = mid - start + 1;
        int r = end - mid;
        // Create temporary arrays to hold left and right subarrays
        int[] L = new int[l];
        int[] R = new int[r];

        // Copy data to left temporary array
        for (int i = 0; i < l; i++) {
            L[i] = arr[start + i];
        }

        // Copy data to right temporary array (starting from mid+1, not mid)
        for (int j = 0; j < r; j++) {
            R[j] = arr[mid + 1 + j];
        }
        // Pointers for left subarray, right subarray, and merged array
        int i1 = 0;
        int i2 = 0;
        int k = start;
        // Merge the two sorted subarrays back into the original array
        // Compare elements from L and R and place the smaller one
        while (i1 < l && i2 < r) {
            if (L[i1] <= R[i2]) {
                arr[k++] = L[i1++];
            } else {
                arr[k++] = R[i2++];
            }
        }

        // Copy remaining elements from left subarray (if any)
        while (i1 < l) {
            arr[k++] = L[i1++];
        }
        // Copy remaining elements from right subarray (if any)
        while (i2 < r) {
            arr[k++] = R[i2++];
        }
    }
}
