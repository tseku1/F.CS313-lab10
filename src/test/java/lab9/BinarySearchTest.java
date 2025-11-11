
package lab9;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BinarySearchTest {

    @Test
    @DisplayName("Loop=0: empty array -> -1 (covers p-use low<=high false on first check)")
    void emptyArray() {
        int[] a = new int[]{};
        assertEquals(-1, BinarySearch.indexOf(a, 42));
    }

    @Test
    @DisplayName("Loop=1: single element found (covers c-use mid in return, p-use midVal==target)")
    void singleElementFound() {
        int[] a = new int[]{7};
        assertEquals(0, BinarySearch.indexOf(a, 7));
    }

    @Test
    @DisplayName("Loop>=2: search goes right then left (covers updates to low and high; All-Uses for low, high)")
    void multipleIterations左右() {
        int[] a = new int[]{1,3,5,7,9,11,13};
        assertEquals(3, BinarySearch.indexOf(a, 7)); // right place
    }

    @Test
    @DisplayName("Not found: covers else-return -1 and p-use conditions")
    void notFound() {
        int[] a = new int[]{2,4,6,8,10,12};
        assertEquals(-1, BinarySearch.indexOf(a, 5));
    }

    @Test
    @DisplayName("Boundary: first and last elements")
    void boundaries() {
        int[] a = new int[]{2,4,6,8,10,12};
        assertEquals(0, BinarySearch.indexOf(a, 2));
        assertEquals(5, BinarySearch.indexOf(a, 12));
    }

    @Test
    @DisplayName("Precondition helper isSorted")
    void isSortedCheck() {
        assertTrue(BinarySearch.isSorted(new int[]{1,2,2,3}));
        assertFalse(BinarySearch.isSorted(new int[]{3,2,1}));
    }
}
