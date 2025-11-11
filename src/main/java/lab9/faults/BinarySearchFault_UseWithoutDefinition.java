
package lab9.faults;

/** Fault: use without definition (reads midVal before it's defined). */
public final class BinarySearchFault_UseWithoutDefinition {
    private BinarySearchFault_UseWithoutDefinition() {}

    public static int indexOf(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            // BUG: midVal is used in predicate before assignment
            int mid = low + (high - low) / 2;
            int midVal = a[mid];
            if (midVal == target) { // use without def
                return 0;
            }
           
            if (midVal < target) {
                low = mid + 1;
            } else if (midVal > target) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
