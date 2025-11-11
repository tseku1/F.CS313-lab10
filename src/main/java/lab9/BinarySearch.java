
package lab9;

/**
 * Iterative binary search over a sorted int[] array.
 * Returns index of target or -1 if not found.
 */
public final class BinarySearch {

    private BinarySearch() {}

    public static int indexOf(int[] a, int target) {
        if (a == null) throw new IllegalArgumentException("a is null");              // L14
        int low = 0;                                                                  // L15 (D low)
        int high = a.length - 1;                                                      // L16 (D high, c-use a)
        while (low <= high) {                                                         // L17 (p-use low, high)
            int mid = low + (high - low) / 2;                                         // L18 (D mid, c-use low, high)
            int midVal = a[mid];                                                      // L19 (D midVal, c-use a, mid)
            if (midVal == target) {                                                   // L20 (p-use midVal, target)
                return mid;                                                           // L21 (c-use mid)
            } else if (midVal < target) {                                             // L22 (p-use midVal, target)
                low = mid + 1;                                                        // L23 (D low, c-use mid)
            } else {                                                                   // L24
                high = mid - 1;                                                       // L25 (D high, c-use mid)
            }                                                                          // L26
        }                                                                              // L27
        return -1;                                                                     // L28
    }

    /** Helper used by tests to make input precondition explicit. */
    public static boolean isSorted(int[] a) {
        if (a == null) return true;
        for (int i = 1; i < a.length; i++) {
            if (a[i-1] > a[i]) return false;
        }
        return true;
    }
}
