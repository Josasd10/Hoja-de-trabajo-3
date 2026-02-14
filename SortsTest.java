import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

public class SortsTest {

    @Test
    public void testGnomeSort() {
        Integer[] arr = {5, 3, 8, 1, 2};
        Sorts.gnomeSort(arr);
        assertTrue(isSorted(arr));
    }

    @Test
    public void testSelectionSort() {
        Integer[] arr = {9, 4, 6, 2, 7};
        Sorts.selectionSort(arr);
        assertTrue(isSorted(arr));
    }

    @Test
    public void testMergeSort() {
        Integer[] arr = {10, 1, 3, 7, 2};
        Sorts.mergeSort(arr);
        assertTrue(isSorted(arr));
    }

    @Test
    public void testQuickSort() {
        Integer[] arr = {15, 3, 9, 8, 5};
        Sorts.quickSort(arr);
        assertTrue(isSorted(arr));
    }

    @Test
    public void testRadixSort() {
        Integer[] arr = {170, 45, 75, 90, 802, 24, 2, 66};
        RadixSort.radixSort(arr);
        assertTrue(isSorted(arr));
    }

    // Método auxiliar
    private boolean isSorted(Integer[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
