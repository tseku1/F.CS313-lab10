
package lab9.faults;

/** Fault: missing update of 'low' causing potential infinite loop or wrong result. */
public final class BinarySearchFault_MissingUpdate {
    private BinarySearchFault_MissingUpdate() {}

    public static int indexOf(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midVal = a[mid];
            if (midVal < target) {
                // BUG: missing low = mid + 1;
            } else if (midVal > target) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
