import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SnippetFileHandler fileHandler = new SnippetFileHandler("snippets.txt");
        fileHandler.createFileIfMissing();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Code Snippet Manager ===");
            System.out.println("1. Add a snippet");
            System.out.println("2. Search snippets");
            System.out.println("3. View all snippets");
            System.out.println("4. Delete a snippet");
            System.out.println("5. Exit");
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
                deleteSnippet(scanner, fileHandler);
            } else if (choice.equals("5")) {
                System.out.println("Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid choice. Please type 1, 2, 3, 4, or 5.");
            }
        }

        scanner.close();
    }

    public static void addSnippet(Scanner scanner, SnippetFileHandler fileHandler) {
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        System.out.print("Enter tags (example: java, loop, array): ");
        String tags = scanner.nextLine().trim();
        if (tags.isEmpty()) {
            tags = "none";
        }

        // Let users type multiple lines of code and stop by typing END on its own line
        System.out.println("Enter your code (type END on a new line when done):");
        String code = "";
        while (true) {
            String line = scanner.nextLine();
            if (line.equals("END")) {
                break;
            }
            if (code.isEmpty()) {
                code = line;
            } else {
                code = code + "\n" + line;
            }
        }

        if (code.trim().isEmpty()) {
            System.out.println("Code cannot be empty.");
            return;
        }

        Snippet newSnippet = new Snippet(title, tags, code);
        fileHandler.saveSnippet(newSnippet);
        System.out.println("Snippet saved!");
    }

    public static void searchSnippets(Scanner scanner, SnippetFileHandler fileHandler) {
        System.out.print("Enter keyword or tag to search: ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }

        ArrayList<Snippet> snippets = fileHandler.loadSnippets();
        int matchCount = 0;

        for (int i = 0; i < snippets.size(); i++) {
            Snippet current = snippets.get(i);
            if (current.matches(keyword)) {
                matchCount++;
                current.print(matchCount);
            }
        }

        if (matchCount == 0) {
            System.out.println("No snippets found matching: " + keyword);
        }
    }

    public static void viewAllSnippets(SnippetFileHandler fileHandler) {
        ArrayList<Snippet> snippets = fileHandler.loadSnippets();
        if (snippets.isEmpty()) {
            System.out.println("No snippets saved yet.");
            return;
        }

        for (int i = 0; i < snippets.size(); i++) {
            snippets.get(i).print(i + 1);
        }
    }

    public static void deleteSnippet(Scanner scanner, SnippetFileHandler fileHandler) {
        ArrayList<Snippet> snippets = fileHandler.loadSnippets();
        if (snippets.isEmpty()) {
            System.out.println("No snippets available to delete.");
            return;
        }

        System.out.println("\nChoose a snippet number to delete:");
        for (int i = 0; i < snippets.size(); i++) {
            System.out.println((i + 1) + ". " + snippets.get(i).getTitle());
        }

        System.out.print("Enter number (or 0 to cancel): ");
        String input = scanner.nextLine().trim();

        int number;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        if (number == 0) {
            System.out.println("Delete cancelled.");
            return;
        }

        if (number < 1 || number > snippets.size()) {
            System.out.println("Number out of range.");
            return;
        }

        Snippet removed = snippets.get(number - 1);
        System.out.print("Are you sure you want to delete \"" + removed.getTitle() + "\"? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (!confirm.equals("y")) {
            System.out.println("Delete cancelled.");
            return;
        }

        snippets.remove(number - 1);
        fileHandler.saveAllSnippets(snippets);
        System.out.println("Deleted: " + removed.getTitle());
    }
}