import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Priklad1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Zadej název stánky: ");
        String title =  sc.nextLine();


        ArrayList<String> paragraphs = new ArrayList<>();
        StringBuilder builder = new StringBuilder();


        Path inputFile = Path.of("Data", "Gener.txt");

        Path outputFile = Path.of("Data", "Index.html");

        try {
            if (!Files.exists(outputFile.getParent())) {
                Files.createDirectories(outputFile.getParent());
            }

            try (BufferedReader reader = Files.newBufferedReader(inputFile);
                 BufferedWriter writer = Files.newBufferedWriter(outputFile)
            ) {
                for (String word = reader.readLine(); word != null; word = reader.readLine()) {
                    if (!word.isEmpty()) {
                        builder.append(word).append("\n");
                    }
                    else {
                        paragraphs.add(builder.toString());
                        builder.delete(0, builder.length());
                    }
                }
                paragraphs.add(builder.toString());
                builder.delete(0, builder.length());

                writer.write("<!DOCTYPE html>\n" +
                        "<html>\n" +
                        "<head>\n" +
                        "<title>" + title + "</title>\n" +
                        "</head>\n" +
                        "<body>\n" +
                        "\n" +
                        "<h1>" + inputFile.getFileName() + "</h1>\n");
                writer.newLine();

                StringBuilder builder2 = new StringBuilder();


                for  (String paragraph : paragraphs) {
                    builder2.append("<p>").append(paragraph).append("</p>\n");
                }

                builder2.append("</body>\n" +
                        "</html>");

                writer.write(builder2.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Chyba při zápisu do souboru:");
            e.printStackTrace();
        }
    }
}
