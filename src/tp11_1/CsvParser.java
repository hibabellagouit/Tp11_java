package tp11_1;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvParser {

    public static List<Record> readCsv(String path) throws IOException {
        return Files.lines(Path.of(path))
                    .skip(1) // ignore header
                    .map(line -> {
                        String[] parts = line.split(",");
                        return new Record(
                            Integer.parseInt(parts[0].trim()),
                            parts[1].trim(),
                            Double.parseDouble(parts[2].trim())
                        );
                    })
                    .toList();
    }

    public static void writeCsv(List<Record> records, String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write("id,name,score");
            bw.newLine();
            for (Record r : records) {
                bw.write(r.getId() + "," + r.getName() + "," + r.getScore());
                bw.newLine();
            }
        }
    }
}

