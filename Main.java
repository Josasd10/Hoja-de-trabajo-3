import java.io.IOException;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws IOException {

        int maxSize = 3000;
        String filename = "numbers.txt";

        Integer[] numbers = NumberGenerator.generateRandomNumbers(maxSize);
        FileManager.saveToFile(numbers, filename);

        int steps = ((maxSize - 10) / 500) + 1;

        int[] sizes = new int[steps];

        long[] gnomeTimes = new long[steps];
        long[] mergeTimes = new long[steps];
        long[] quickTimes = new long[steps];
        long[] selectionTimes = new long[steps];
        long[] radixTimes = new long[steps];

        long[] gnomeOrderedTimes = new long[steps];
        long[] mergeOrderedTimes = new long[steps];
        long[] quickOrderedTimes = new long[steps];
        long[] selectionOrderedTimes = new long[steps];
        long[] radixOrderedTimes = new long[steps];

        int index = 0;

        for (int size = 10; size <= maxSize; size += 500) {

            sizes[index] = size;
            Integer[] data = Arrays.copyOf(numbers, size);

            // DESORDENADO
            gnomeTimes[index] = measure(() -> Sorts.gnomeSort(data.clone()));
            mergeTimes[index] = measure(() -> Sorts.mergeSort(data.clone()));
            quickTimes[index] = measure(() -> Sorts.quickSort(data.clone()));
            selectionTimes[index] = measure(() -> Sorts.selectionSort(data.clone()));
            radixTimes[index] = measure(() -> RadixSort.radixSort(data.clone()));

            // ORDENADO
            Integer[] ordered = data.clone();
            Arrays.sort(ordered);

            gnomeOrderedTimes[index] = measure(() -> Sorts.gnomeSort(ordered.clone()));
            mergeOrderedTimes[index] = measure(() -> Sorts.mergeSort(ordered.clone()));
            quickOrderedTimes[index] = measure(() -> Sorts.quickSort(ordered.clone()));
            selectionOrderedTimes[index] = measure(() -> Sorts.selectionSort(ordered.clone()));
            radixOrderedTimes[index] = measure(() -> RadixSort.radixSort(ordered.clone()));

            System.out.println("Tamaño " + size + " procesado.");
            index++;
        }

        // 🔥 AQUÍ SE CONECTA CON EXCEL
        ExcelExporter.exportFullResults(
                sizes,
                gnomeTimes, mergeTimes, quickTimes, selectionTimes, radixTimes,
                gnomeOrderedTimes, mergeOrderedTimes, quickOrderedTimes,
                selectionOrderedTimes, radixOrderedTimes
        );

        System.out.println("Excel generado correctamente.");
    }

    private static long measure(Runnable algorithm) {
        long start = System.nanoTime();
        algorithm.run();
        long end = System.nanoTime();
        return end - start;
    }
}
