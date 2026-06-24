public class InterpolationSearch {

    /**
     * Finds the target in a sorted array using Interpolation Search.
     * * @param arr    The sorted array to search through
     * @param target The value you are looking for
     * @return The index of the target, or -1 if not found.
     */
    public static int interpolationSearch(int[] arr, int target) {
        int lo = 0;
        int hi = (arr.length - 1);

        // Since the array is sorted, an element present in the array must be
        // in the range defined by the corners
        while (lo <= hi && target >= arr[lo] && target <= arr[hi]) {
            
            // If the search space is reduced to one element
            if (lo == hi) {
                if (arr[lo] == target) return lo;
                return -1;
            }

            // Probing the position keeping uniform distribution in mind
            int pos = lo + (((hi - lo) / (arr[hi] - arr[lo])) * (target - arr[lo]));

            // Target found
            if (arr[pos] == target) {
                return pos;
            }

            // If target is larger, it must be in the upper part
            if (arr[pos] < target) {
                lo = pos + 1;
            }
            // If target is smaller, it must be in the lower part
            else {
                hi = pos - 1;
            }
        }
        return -1;
    }

    // --- Example Usage ---
    public static void main(String[] args) {
        // Note: Interpolation search requires a sorted array
        int[] dataset = {10, 12, 13, 16, 18, 19, 20, 21, 22, 23, 24, 33, 35, 42, 47};
        int searchValue = 18;

        int index = interpolationSearch(dataset, searchValue);

        if (index != -1) {
            System.out.println("Element " + searchValue + " found at index " + index);
        } else {
            System.out.println("Element " + searchValue + " not found in the array.");
        }
    }
}