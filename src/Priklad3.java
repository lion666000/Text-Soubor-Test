import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Priklad3 {
    public static void main(String[] args) {
        ArrayList<String> secret = new ArrayList<>();
        ArrayList<String> censoredOutput = new ArrayList<>();

        boolean censored = false;


        Path indexFile = Path.of("Data", "zakazana_slova.txt");

        Path checkFile = Path.of("Data", "text_ke_kontrole.txt");

        Path outputFile = Path.of("Data", "text_cenzura.txt");

        try {
            if (!Files.exists(outputFile.getParent())) {
                Files.createDirectories(outputFile.getParent());
            }

            try (BufferedReader reader = Files.newBufferedReader(indexFile);
                 BufferedReader reader2 = Files.newBufferedReader(checkFile);
                 BufferedWriter writer = Files.newBufferedWriter(outputFile)
            ) {
                for (String word = reader.readLine(); word != null; word = reader.readLine()) {
                    secret.add(word);
                }

                for (String row = reader2.readLine(); row != null; row = reader2.readLine()) {
                    StringBuilder builder = new StringBuilder();
                    StringBuilder stars = new StringBuilder();

                    for (String s : secret) {
                        if (row.contains(s)) {

                            for (int i = 0; i < s.length(); i++) {
                                stars.append("*");
                            }

                            builder.append(row.replace(s, stars.toString()));

                            censoredOutput.add(builder.toString());

                            builder = new StringBuilder();
                            stars = new StringBuilder();

                            if (row.contains(s)){
                                break;
                            }
                        }
                    }
                }

                writer.write(censoredOutput.toString());
                writer.newLine();


            }
        } catch (IOException e) {
            System.out.println("Chyba při zápisu do souboru:");
            e.printStackTrace();
        }
    }
}
