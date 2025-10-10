import java.util.Arrays;

/**
 * Implements the binary search algorithm to find an element in a sorted array.
 */
public class BinarySearch {

    /**
     * Performs a binary search on the given sorted array.
     *
     * @param arr    The sorted array to search in.
     * @param target The element to search for.
     * @return The index of the target element if found; otherwise, -1.
     */
    public int search(int[] arr, int target) {
        // Check for a null or empty array to avoid errors.
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int left = 0;
        int right = arr.length - 1;

        // Continue searching as long as the left pointer is not past the right pointer.
        while (left <= right) {
            // Calculate the middle index to prevent potential integer overflow.
            int mid = left + (right - left) / 2;

            // Case 1: The middle element is the target.
            if (arr[mid] == target) {
                return mid; // Target found! 🎉
            }

            // Case 2: The target is in the left half of the array.
            if (arr[mid] > target) {
                right = mid - 1; // Discard the right half.
            }
            // Case 3: The target is in the right half of the array.
            else {
                left = mid + 1; // Discard the left half.
            }
        }

        // If the loop finishes, the target was not in the array.
        return -1;
    }

    public static void main(String[] args) {
        BinarySearch bs = new BinarySearch();
        int[] sortedArray = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target1 = 23;
        int target2 = 10;

        int result1 = bs.search(sortedArray, target1);
        int result2 = bs.search(sortedArray, target2);

        System.out.println("Sorted Array: " + Arrays.toString(sortedArray));
        System.out.println("Searching for " + target1 + "...");
        if (result1 != -1) {
            System.out.println("Element found at index: " + result1);
        } else {
            System.out.println("Element not found.");
        }

        System.out.println("\nSearching for " + target2 + "...");
        if (result2 != -1) {
            System.out.println("Element found at index: " + result2);
        } else {
            System.out.println("Element not found.");
        }
    }
}
