import java.io.*;
import java.util.ArrayList;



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

    public static int totalWords(ArrayList<String> fileLines){
    //put line into words array and split by each space. 
    int wordCount = 0;
    for(String line : fileLines){
        String[] words = line.split("\\s+");
        //Counts each word
        wordCount += words.length;
    }

   return wordCount;


}

    public static ArrayList<String> getUniqueWords(ArrayList<String> fileLines){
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

