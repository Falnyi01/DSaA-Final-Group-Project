import java.io.File;
import java.util.ArrayList;
public class Main{

    public static void main(String[] args) {
        ArrayList<String> mywords = FileAnalyzer.readFile("src\\test.txt");
        ArrayList<String> myUniqueWords = FileAnalyzer.getUniqueWords(mywords);
        HashMap testMap = new HashMap();
        
        for (String word : mywords) {
            System.out.println(word);
            testMap.insert(word);
            
        }

        System.out.println(FileAnalyzer.totalWords(mywords));
        System.out.println();
        
        for (String word : myUniqueWords) {
            System.out.print(word);
            System.out.print(" ");
        }

        System.out.println(FileAnalyzer.totalWords(myUniqueWords));


    }

}
