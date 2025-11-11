
package lab9.faults;

/** Fault: dead definition (assignment to 'mid' that is overwritten before use). */
public final class BinarySearchFault_DeadDefinition {
    private BinarySearchFault_DeadDefinition() {}

    public static int indexOf(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            int mid = 0; // dead def: immediately overwritten
            mid = low + (high - low) / 2;
            int midVal = a[mid];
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
