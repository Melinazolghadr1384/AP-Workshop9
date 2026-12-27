import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class FileProcessor implements Runnable {

    private final Path file;
    private final Set<String> uniqueWords = new HashSet<>();

    private long count;
    private long totalLength;
    private IOException error;

    public FileProcessor(Path file) {
        this.file = file;
    }

    @Override
    public void run() {

        try (BufferedReader reader = Files.newBufferedReader(file)) {

            String word;

            while ((word = reader.readLine()) != null) {

                word = word.trim();

                if (word.isEmpty()) continue;

                uniqueWords.add(word);
                count++;
                totalLength += word.length();
            }

        } catch (IOException e) {
            error = e;
        }
    }

    public void checkError() throws IOException {
        if (error != null)
            throw new IOException("Cannot read " + file, error);
    }

    public Set<String> getUniqueWords() {
        return uniqueWords;
    }

    public long getCount() {
        return count;
    }

    public long getTotalLength() {
        return totalLength;
    }
}
