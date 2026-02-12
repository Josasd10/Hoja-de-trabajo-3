import java.io.IOException;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws IOException {

        int maxSize = 3000;
        String filename = "numbers.txt";

        // Generar archivo
        Integer[] numbers = NumberGenerator.generateRandomNumbers(maxSize);
        FileManager.saveToFile(numbers, filename);

        for (int size = 10; size <= maxSize; size += 500) {

            Integer[] data = Arrays.copyOf(numbers, size);

            // GNOME
            Integer[] copy1 = data.clone();
            long start = System.nanoTime();
            Sorts.gnomeSort(copy1);
            long end = System.nanoTime();
            System.out.println("Gnome " + size + ": " + (end - start));

            // MERGE
            Integer[] copy2 = data.clone();
            start = System.nanoTime();
            Sorts.mergeSort(copy2);
            end = System.nanoTime();
            System.out.println("Merge " + size + ": " + (end - start));

            // QUICK
            Integer[] copy3 = data.clone();
            start = System.nanoTime();
            Sorts.quickSort(copy3);
            end = System.nanoTime();
            System.out.println("Quick " + size + ": " + (end - start));

            // SELECTION
            Integer[] copy4 = data.clone();
            start = System.nanoTime();
            Sorts.selectionSort(copy4);
            end = System.nanoTime();
            System.out.println("Selection " + size + ": " + (end - start));

            // RADIX
            Integer[] copy5 = data.clone();
            start = System.nanoTime();
            RadixSort.radixSort(copy5);
            end = System.nanoTime();
            System.out.println("Radix " + size + ": " + (end - start));

            System.out.println("----------------------");
        }
    }
}