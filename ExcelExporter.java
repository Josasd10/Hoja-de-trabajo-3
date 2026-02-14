import java.io.FileWriter;
import java.io.IOException;

public class ExcelExporter {

    public static void exportFullResults(
            int[] sizes,
            long[] gnome, long[] merge, long[] quick, long[] selection, long[] radix,
            long[] gnomeOrd, long[] mergeOrd, long[] quickOrd,
            long[] selectionOrd, long[] radixOrd) throws IOException {

        FileWriter writer = new FileWriter("Resultados_Sorts.csv");

        // 🔥 Usamos ; en lugar de ,
        writer.append("n;");
        writer.append("Gnome Desordenado;");
        writer.append("Merge Desordenado;");
        writer.append("Quick Desordenado;");
        writer.append("Selection Desordenado;");
        writer.append("Radix Desordenado;");
        writer.append("Gnome Ordenado;");
        writer.append("Merge Ordenado;");
        writer.append("Quick Ordenado;");
        writer.append("Selection Ordenado;");
        writer.append("Radix Ordenado\n");

        for (int i = 0; i < sizes.length; i++) {

            writer.append(String.valueOf(sizes[i])).append(";");
            writer.append(String.valueOf(gnome[i])).append(";");
            writer.append(String.valueOf(merge[i])).append(";");
            writer.append(String.valueOf(quick[i])).append(";");
            writer.append(String.valueOf(selection[i])).append(";");
            writer.append(String.valueOf(radix[i])).append(";");
            writer.append(String.valueOf(gnomeOrd[i])).append(";");
            writer.append(String.valueOf(mergeOrd[i])).append(";");
            writer.append(String.valueOf(quickOrd[i])).append(";");
            writer.append(String.valueOf(selectionOrd[i])).append(";");
            writer.append(String.valueOf(radixOrd[i])).append("\n");
        }

        writer.flush();
        writer.close();
    }
}
