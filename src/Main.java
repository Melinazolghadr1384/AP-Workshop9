import java.io.IOException;
import java.nio.file.Path;
import java.util.Set;
import java.util.TreeSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)
            throws InterruptedException, IOException {

        int fileCount = 20;

        FileProcessor[] tasks = new FileProcessor[fileCount];
        Thread[] threads = new Thread[fileCount];

        for (int i = 0; i < fileCount; i++) {

            Path file = Path.of("assets",
                    "file_" + (i + 1) + ".txt");

            tasks[i] = new FileProcessor(file);

            threads[i] = new Thread(tasks[i],
                    "Reader-" + (i + 1));

            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        Set<String> words = new TreeSet<>();

        long count = 0;
        long totalLength = 0;

        for (FileProcessor task : tasks) {

            task.checkError();

            words.addAll(task.getUniqueWords());

            count += task.getCount();

            totalLength += task.getTotalLength();
        }

        if (count == 0) {
            System.out.println("No words found.");
            return;
        }

        String shortest = null;
        String longest = null;

        for (String word : words) {

            if (shortest == null ||
                    word.length() < shortest.length()) {

                shortest = word;
            }

            if (longest == null ||
                    word.length() > longest.length()) {

                longest = word;
            }
        }

        System.out.println("Unique words: " + words.size());

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("Word Analyzer Project - AP Lab Workshop 9");
            System.out.println();

            System.out.println("1) Words Count");
            System.out.println("2) Longest word and its length");
            System.out.println("3) Shortest word and its length");
            System.out.println("4) All words length average");
            System.out.println("0) Exit");

            System.out.print("Please input the criteria number: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            System.out.println();

            switch (choice) {

                case "1":
                    System.out.println("Words Count: " + words.size());
                    break;

                case "2":
                    System.out.println("Longest word: " + longest);
                    System.out.println("Length: " + longest.length());
                    break;

                case "3":
                    System.out.println("Shortest word: " + shortest);
                    System.out.println("Length: " + shortest.length());
                    break;

                case "4":
                    double average = (double) totalLength / count;
                    System.out.printf("Average length: %.2f%n", average);
                    break;

                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid input! Try again.");
            }
        }

        scanner.close();
        }
    }