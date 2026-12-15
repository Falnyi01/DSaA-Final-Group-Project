import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Hardcoded file path for testing
        String path = "C:\\Users\\bitru\\GitHub\\DSaA-Final-Group-Project\\test.txt";
        

        // allow user input later
        // System.out.print("Enter the file path: ");
        // path = sc.nextLine();

        System.out.println(new java.io.File(path).getAbsolutePath());
        FileAnalyzer analyzer;

        try {
            analyzer = new FileAnalyzer(path);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            scanner.close();
            return;
        }

        int choice = 0;

        while (choice != 6) {

            System.out.println("=============== MENU ===============");
            System.out.println("1. Display original file");
            System.out.println("2. Display words in alphabetical order");
            System.out.println("3. Display the most frequent word(s)");
            System.out.println("4. Display total word count");
            System.out.println("5. Display unique words");
            System.out.println("6. Exit");

            System.out.print("Please enter a menu number: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.println("=============== Original File ===============");

                    try {
                        System.out.println(Files.readString(Paths.get(path)));
                    } catch (IOException e) {
                        System.out.println("Unable to read file.");
                    }
                }

                case 2 ->
                    System.out.println("=============== Alphabetical Order ===============\n"
                            + analyzer.alphabeticalOrder());

                case 3 ->
                    System.out.println(analyzer.mostFrequent());

                case 4 ->
                    System.out.println("Total word count: "
                            + analyzer.totalWords());

                case 5 ->
                    System.out.println("=============== Unique Words ===============\n"
                            + analyzer.uniqueWords());

                case 6 ->
                    System.out.println("Exiting program...");

                default ->
                    System.out.println("Invalid selection. Enter a number between 1 and 6.");
            }

            if (choice != 6) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}