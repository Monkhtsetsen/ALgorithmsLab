import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class AlgorithmsTest {

    int[] arr = {5, 2, 9, 1, 5, 6};

    @Test
    public void testInsertionSort() {
        System.out.println("\n Running insertionSort test");
        System.out.println("Input: " + Arrays.toString(arr));
        int[] sorted = Algorithms.insertionSort(arr);
        System.out.println("Output: " + Arrays.toString(sorted));
        assertArrayEquals(Arrays.stream(arr).sorted().toArray(), sorted);
        System.out.println("insertionSort passed");
    }

    @Test
    public void testMergeSort() {
        System.out.println("\nRunning mergeSort test");
        System.out.println("Input: " + Arrays.toString(arr));
        int[] sorted = Algorithms.mergeSort(arr);
        System.out.println("Output: " + Arrays.toString(sorted));
        assertArrayEquals(Arrays.stream(arr).sorted().toArray(), sorted);
        System.out.println("mergeSort passed");
    }

    @Test
    public void testRecursiveBinarySearch() {
        System.out.println("\nRunning recursiveBinarySearch test");
        int[] sorted = Arrays.stream(arr).sorted().toArray();
        int target = 5;
        System.out.println("Input: " + Arrays.toString(sorted) + ", target: " + target);
        int index = Algorithms.recursiveBinarySearch(sorted, target);
        System.out.println("Found index: " + index + ", value at index: " + sorted[index]);
        assertEquals(target, sorted[index]);
        System.out.println("recursiveBinarySearch passed");
    }

    @Test
    public void testMaxDivideConquer() {
        System.out.println("\nRunning maxDivideConquer test");
        System.out.println("Input: " + Arrays.toString(arr));
        int maxVal = Algorithms.maxDivideConquer(arr);
        System.out.println("Max value: " + maxVal);
        assertEquals(Arrays.stream(arr).max().getAsInt(), maxVal);
        System.out.println("maxDivideConquer passed");
    }
}
