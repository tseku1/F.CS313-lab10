
package lab9.faults;

/** Fault: wrong variable used in update (uses 'high' where 'low' should be updated). */
public final class BinarySearchFault_WrongVariable {
    private BinarySearchFault_WrongVariable() {}

    public static int indexOf(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midVal = a[mid];
            if (midVal < target) {
                // BUG: should update low = mid + 1;
                high = mid + 1; 
            } else if (midVal > target) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
