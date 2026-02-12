error id: file:///C:/Users/joses/OneDrive/Desktop/estructura%20de%20datos/Hoja%20de%20trabajo3/Hoja-de-trabajo-3/FileManager.java:java/util/Collection#toArray(+2).
file:///C:/Users/joses/OneDrive/Desktop/estructura%20de%20datos/Hoja%20de%20trabajo3/Hoja-de-trabajo-3/FileManager.java
empty definition using pc, found symbol in pc: java/util/Collection#toArray(+2).
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 832
uri: file:///C:/Users/joses/OneDrive/Desktop/estructura%20de%20datos/Hoja%20de%20trabajo3/Hoja-de-trabajo-3/FileManager.java
text:
```scala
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
        return list.@@toArray(Integer[]::new);
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/Collection#toArray(+2).