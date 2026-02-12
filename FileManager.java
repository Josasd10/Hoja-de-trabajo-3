import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public static void saveToFile(Integer[] numbers, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Integer num : numbers) {
                writer.write(num.toString());
                writer.newLine();
            }
        }
    }

    public static Integer[] readFromFile(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        List<Integer> list = new ArrayList<>();
        String line;

        while ((line = reader.readLine()) != null) {
            list.add(Integer.valueOf(line));
        }

        reader.close();
        return list.toArray(new Integer[0]);
    }
}
