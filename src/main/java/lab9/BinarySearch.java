
package lab9;

/**
 * Iterative binary search over a sorted int[] array.
 * Returns index of target or -1 if not found.
 */
public final class BinarySearch {

    private BinarySearch() {}

public static int indexOf(int[] a, int target) {
    if (a == null) throw new IllegalArgumentException("a is null"); // L14: Оролтын массив null бол алдаа шиднэ.

        int low = 0;                         // L15: Доод хязгаар эхлүүлэв (D: low).
        int high = a.length - 1;             // L16: Дээд хязгаарыг сүүлийн индексээр тогтоов (D: high, c-use: a.length).

        while (low <= high) {                // L17: Давталт үргэлжлэх эсэхийг шалгах нөхцөл (p-use: low, high).
            int mid = low + (high - low) / 2;// L18: Дундаж индексыг тооцоолно (D: mid, c-use: low, high).
            int midVal = a[mid];             // L19: Дундаж байрлалын утгыг уншина (D: midVal, c-use: a, mid).

            if (midVal == target) {          // L20: Зорилтот утгатай тэнцүү эсэх (p-use: midVal, target).
                return mid;                  // L21: Таарсан тул индексыг буцаана (c-use: mid).
            } else if (midVal < target) {    // L22: Зорилтот утга баруун талд байна уу? (p-use: midVal, target)
                low = mid + 1;               // L23: Доод хязгаарыг нэгээр шилжүүлэв (D: low, c-use: mid).
            } else {                          // L24: Эсрэг буюу зүүн талд байгаа тохиолдол
                high = mid - 1;              // L25: Дээд хязгаарыг нэгээр бууруулна (D: high, c-use: mid).
            }                                 // L26: if–else блокын төгсгөл
        }                                     // L27: while давталтын төгсгөл

        return -1;                            // L28: Олдоогүй — -1 буцаана.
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
