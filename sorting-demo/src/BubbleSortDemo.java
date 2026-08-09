import java.util.Arrays;

public class BubbleSortDemo {
    public static void main(String[] args) {
        int[] arr = {9, 2, 3, 1, 0, 4, 2};
        System.out.println("Before Sorting " + Arrays.toString(arr));
        new BubbleSortDemo().bubbleSortMethod(arr);
        System.out.println("After Sorting " + Arrays.toString(arr));
    }

    private void bubbleSortMethod(int[] arr) {
        int n = arr.length;
        // Outer loop: perform n-1 passes through the array
        for (int i = 0; i < n - 1; i++) {
            // Flag to optimize: if no swaps occur, array is already sorted
            boolean swapped = false;
            // Inner loop: compare adjacent elements and bubble larger ones to the right
            // With each pass, the largest unsorted element settles at the end
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap adjacent elements if they're in wrong order
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            // If no swaps occurred, array is sorted - early exit optimization
            if (!swapped) {
                break;
            }
        }
    }

    private void swap(int[] arr, int left, int right) {
        // Swap two elements using a temporary variable
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }
}
