package tp11_1;


import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Lecture input.txt ===");
            TextReader.readLines("file1.txt");

            System.out.println("\n=== Copie avec résumé ===");
            TextWriter.copyWithSummary("file1.txt", "file1.txt");

            List<Record> all = CsvParser.readCsv("Classeur1.csv");
            List<Record> passed = all.stream()
                                     .filter(r -> r.getScore() >= 50)
                                     .toList();
            CsvParser.writeCsv(passed, "Classeur1.csv");

            ObjectSerializer.serialize(all, "records.ser");
            List<Record> loaded = ObjectSerializer.deserialize("records.ser");
            System.out.println("\n=== Objets désérialisés ===");
            loaded.forEach(System.out::println);

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}
