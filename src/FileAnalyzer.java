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
Reads the file and inserts normalized words into the tree.
     *
@param path the file path to read
     */
    public void readFile(String path) {


        try {
            file = new File(path);
            Scanner reader = new Scanner(file);


            while (reader.hasNextLine()) {
                String line = reader.nextLine();


                // Split words around characters outside the alphabet.
                String[] words =
                        line.toLowerCase().split("[^a-z]+");


                // Add words to tree
                for(int i = 0; i < words.length; i++) {
                    if (!words[i].isEmpty())
                        wordMap.insert(words[i]);
                }
            }


            reader.close();


        } catch (
                FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
    
    



    public int totalWords(ArrayList<String> fileLines){
    //put line into words array and split by each space. 
    int wordCount = 0;
    for(String line : fileLines){
        String[] words = line.split("\\s+");
        //Counts each word
        wordCount += words.length;
    }

   return wordCount;


}

    public ArrayList<String> getUniqueWords(ArrayList<String> fileLines){
        ArrayList<String> uniqueWords = new ArrayList<>();
    //Adds each word if the arraylist does not contain the word.        
        for (String line : fileLines) {
            String[] words = line.split("\\s+");
            for (String word : words) {
                word = word.toLowerCase().replaceAll("[^a-z]", "");
                if(!uniqueWords.contains(word)){
                uniqueWords.add(word);
                }
            }
        }
        return uniqueWords;

    }


/*   public String mostFrequentWords(ArrayList<String> fileLines){
        
        int maxValue = 0;
        String[] topThreeWords = new String[3];

// Goes through lines to add words and frequency to HashMap
        for (String line : fileLines) {
            String[] words = line.split("\\s+");
            for (String word : words) {
                cleanWord(word);
                if(){
                    
                }
                else{
                    
                }
            }
        }


    }
*/
    private String cleanWord(String word){
        return word.toLowerCase().replaceAll("[^a-z]", "");
    }


}

