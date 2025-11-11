
package lab9.faults;

/** Fault: definition overshadowing the parameter 'target'. */
public final class BinarySearchFault_DefinitionOvershadowing {
    private BinarySearchFault_DefinitionOvershadowing() {}

    public static int indexOf(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midVal = a[mid];
            int target_shadow = midVal; // introduces confusion; logic now wrong
            if (midVal < target_shadow) {
                low = mid + 1;
            } else if (midVal > target_shadow) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
