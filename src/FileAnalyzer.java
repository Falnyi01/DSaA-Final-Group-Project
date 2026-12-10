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

    public int totalWords(ArrayList<String> fileLines){

    int wordCount = 0;
    for(String line : fileLines){
        String[] words = line.split("\\s+");
        wordCount += words.length;
    }

   return wordCount;


}

    public String getUniqueWords(ArrayList<String> fileLines){
        ArrayList<String> uniqueWords = new ArrayList<>();

        for (String line : fileLines) {
            
        }


    }
}

