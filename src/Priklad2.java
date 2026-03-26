import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class Priklad2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        int wordCount = 0;
        int totalLenght = 0;
        int averageLenght = 0;

        ArrayList<String> longestWords = new ArrayList<>();
        int longestWordLenght = 0;

        ArrayList<String> shortestWords = new ArrayList<>();
        int shortestWordLenght = 0;


        Path inputFile = Path.of("Data", "slova_opravene.txt");

        Path outputFile = Path.of("Data", "statistika.txt");


        try {
            if (!Files.exists(inputFile.getParent())) {
                Files.createDirectories(inputFile.getParent());
            }

            try (BufferedReader reader = Files.newBufferedReader(inputFile);
                 BufferedReader reader2 = Files.newBufferedReader(inputFile);
                 BufferedWriter writer = Files.newBufferedWriter(outputFile)
            ) {
                for (String word = reader.readLine(); word != null; word = reader.readLine()) {
                    word = word.trim();

                    wordCount++;
                    totalLenght += word.length();

                    if  (word.length() > longestWordLenght) {
                        longestWordLenght = word.length();
                    }

                    if (wordCount == 1) {
                        shortestWordLenght = word.length();
                    }

                    if (word.length() < shortestWordLenght) {
                        shortestWordLenght = word.length();
                    }


                }



                for (String word = reader2.readLine(); word != null; word = reader2.readLine()) {
                    word = word.trim();

                    if (word.length() == longestWordLenght) {
                        System.err.println(word);
                        longestWords.add(word);
                    }
                    else if (word.length() == shortestWordLenght) {
                        System.err.println(word);
                        shortestWords.add(word);
                    }


                }


                averageLenght = totalLenght / wordCount;


                writer.write("Celkový počet slov : " + wordCount + "\n");
                writer.newLine();
                writer.write("Průměrná délka slova : " + averageLenght + "\n");
                writer.newLine();
                writer.write("\nNejdelší slovo/a :");
                writer.newLine();
                for  (String word : longestWords) {
                    System.out.println(word);
                    writer.write("    " + word);
                    writer.newLine();
                }


                writer.write("\nNejkratší slovo/a : ");
                writer.newLine();
                for  (String word : shortestWords) {
                    System.out.println(word);
                    writer.write("    " + word);
                    writer.newLine();
                }


            }

            System.out.println("Zápis proběhl úspěšně.");
            System.out.println("Absolutní inputFile: " + inputFile.toAbsolutePath());
            System.out.println("Absolutní outputFile: " + outputFile.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Chyba při zápisu do souboru:");
            e.printStackTrace();
        }


        while(true){
            System.out.println("Zadejte část hledaného slova: ");
            String search = sc.nextLine();

            System.out.println("Slova obsahující toto slovo:");

            try (BufferedReader reader = Files.newBufferedReader(inputFile)) {
                for (String word = reader.readLine(); word != null; word = reader.readLine()) {
                    search.trim();
                    word.trim();

                    if (word.contains(search)) {
                        System.out.println(word);
                    }
                }
            } catch (IOException e) {
                System.out.println("Chyba při zápisu do souboru:");
                e.printStackTrace();
            }
        }


    }
}
