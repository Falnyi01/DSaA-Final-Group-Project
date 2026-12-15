import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileAnalyzer{

    File file;
    HashMap wordMap = new HashMap();


    /**
    Creates an analyzer and reads words from a file.
        *
    @param path the file path to analyze
    */
    FileAnalyzer(String path) {

        readFile(path);
    }


    /**
Reads the file and inserts normalized words into the hashmap.
     *
@param path the file path to read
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


    public int totalWords(){
        return wordMap.getCount();
    }

   public void getUniqueWords(ArrayList<String> fileLines){
        System.out.println(wordMap.uniqueWords());

    }

    public String alphabeticalOrder() {
        return wordMap.alphabeticalOrder();
    }

    public String mostFrequent() {
        return wordMap.mostFrequent();
    }

    public String uniqueWords() {
        return wordMap.uniqueWords();
}


}
