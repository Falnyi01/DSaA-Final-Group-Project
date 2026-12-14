import java.util.ArrayList;
import java.util.Scanner;
public class Main{

    public static void main(String[] args) {

        ArrayList<String> mywords = FileAnalyzer.readFile("src\\test.txt");
        ArrayList<String> myUniqueWords = FileAnalyzer.getUniqueWords(mywords);
        HashMap testMap = new HashMap();
        
        for (String line : mywords) {
            System.out.println(line);
            String[] word = line.split("\\s+");
            for (String words : word){
                testMap.insert(words);
            }
        }
        

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 7){
        System.out.println("=============== MENU ===============");
        System.out.println("1. Display original file");
        System.out.println("2. Display words in alphabetical order");
        System.out.println("3. Display the most frequent word");
        System.out.println("4. Display top N most frequent words");
        System.out.println("5. Display total word count");
        System.out.println("6. Display total unique word count");
        System.out.println("7. Exit");

        System.out.println("Please enter a number for your menu");
        choice = sc.nextInt();
        
        switch(choice){
            case 1 ->
                System.out.println(FileAnalyzer.totalWords(mywords));
            case 2 ->
                System.out.println("=============== Alphabetical Order ===============\n" 
                + testMap.alphabeticalOrder());
            case 3 ->
                System.out.println("The most frequently used word in the file is...\n" 
                + testMap.mostFrequent());
            case 4 ->
                System.out.println(testMap.mostNFrequent());
            case 5 ->
                System.out.println("The total word count in the file is...\n"
                 + FileAnalyzer.totalWords(mywords));
            case 6 ->
                System.out.println("=============== Unique Words ===============\n" 
                + testMap.uniqueWords());
            default ->
                System.out.println("Invalid selection. Please enter a number between 1 and 7.");
        }
        
        System.out.println("Press any button to continue...");
        sc.nextLine();
        sc.nextLine();
        }

        








    

        System.out.println(FileAnalyzer.totalWords(mywords));
        System.out.println();
        
        for (String word : myUniqueWords) {
            System.out.print(word);
            System.out.print(" ");
        }

        System.out.println(FileAnalyzer.totalWords(myUniqueWords));

        System.out.println(testMap.alphabeticalOrder());







    }

}
