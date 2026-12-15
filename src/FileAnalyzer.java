import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Reads a text file and provides word-frequency and ordering operations.
 */
public class FileAnalyzer {

    // The source file and the data structure containing normalized words.
    private File file;
    private HashMap wordMap = new HashMap();

    /**
     * Creates an analyzer and reads words from a file.
     *
     * @param path the file path to analyze
     * @throws IllegalArgumentException if the file cannot be found
     */
    public FileAnalyzer(String path) {
        readFile(path);
    }

    /**
     * Reads the file and inserts normalized alphabetic words into the hash map.
     *
     * @param path the file path to read
     * @throws IllegalArgumentException if the file cannot be found
     */
    private void readFile(String path) {
        try {
            file = new File(path);
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();

                // Split words around characters outside the alphabet.
                String[] words =
                        line.toLowerCase().split("[^a-z]+");

                // Add words to hashmap, ignoring empty strings.
                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordMap.insert(word);
                    }
                }
            }

            reader.close();
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("File not found.", e);
        }
    }

    /**
     * Returns the total number of word occurrences in the file.
     *
     * @return the total word count
     */
    public int totalWords() {
        return wordMap.getCount();
    }

    /**
     * Prints the words that occur only once.
     *
     * @param fileLines unused list retained for compatibility
     */
    public void getUniqueWords(ArrayList<String> fileLines) {
        System.out.println(wordMap.uniqueWords());
    }

    /**
     * Returns words in alphabetical bucket and insertion order.
     *
     * @return the alphabetical word report
     */
    public String alphabeticalOrder() {
        return wordMap.alphabeticalOrder();
    }

    /**
     * Returns words having the greatest frequency.
     *
     * @return the most-frequent-word report
     */
    public String mostFrequent() {
        return wordMap.mostFrequent();
    }

    /**
     * Returns words that occur exactly once.
     *
     * @return the unique-word report
     */
    public String uniqueWords() {
        return wordMap.uniqueWords();
    }
}
