import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;


public class FileAnalyzer{
    //Reads file and puts lines from the file into an arraylist
    public static ArrayList<String> readFile(String fileName){
        ArrayList<String> fileLines = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = br.readLine()) != null ){
                fileLines.add(line);
            }
        } catch (IOException e) {
           System.out.println("Error reading file");
        }

     return fileLines;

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


    public string mostFrequentWords(ArrayList<String> fileLines){
        HashMap<String, Integer> wordPValue = new HashMap<>();
        int maxValue = 0;
        String[] topThreeWords = new String[3];

// Goes through lines to add words and frequency to HashMap
        for (String line : fileLines) {
            String[] words = line.split("\\s+");
            for (String word : words) {
                word = word.toLowerCase().replaceAll("[^a-z]", "");
                if(wordPValue.containsKey(word)){
                    wordPValue.put(word, wordPValue.get(word) + 1);
                }
                else{
                    wordPValue.put(word, 0);
                }
            }
        }
//FIX WHATEVER THIS DOES
        for (String word : wordPValue.keySet()) {
            if (wordPValue.get(word) > maxValue) {
                maxValue = wordPValue.get(word);
            }

        }

    }


}

