import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SnippetFileHandler fileHandler = new SnippetFileHandler("snippets.txt");
        boolean running = true;

        while (running) {
            System.out.println("\n=== Code Snippet Manager ===");
            System.out.println("1. Add a snippet");
            System.out.println("2. Search snippets");
            System.out.println("3. View all snippets");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Read menu choice as text instead of nextInt() so leftover Enter keys do not skip inputs
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                addSnippet(scanner, fileHandler);
            } else if (choice.equals("2")) {
                searchSnippets(scanner, fileHandler);
            } else if (choice.equals("3")) {
                viewAllSnippets(fileHandler);
            } else if (choice.equals("4")) {
                System.out.println("Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid choice. Please type 1, 2, 3, or 4.");
            }
        }

        scanner.close();
    }

    public static void addSnippet(Scanner scanner, SnippetFileHandler fileHandler) {
        System.out.println("Add snippet coming next.");
    }

    public static void searchSnippets(Scanner scanner, SnippetFileHandler fileHandler) {
        System.out.println("Search snippets coming next.");
    }

    public static void viewAllSnippets(SnippetFileHandler fileHandler) {
        System.out.println("View all snippets coming next.");
    }
}