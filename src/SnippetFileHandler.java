import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class SnippetFileHandler {
    private File file;

    // Use custom divider lines instead of commas because Java code has commas and multiple lines
    private static final String START_TAG = "===SNIPPET===";
    private static final String END_TAG = "===END===";

    public SnippetFileHandler(String fileName) {
        this.file = new File(fileName);
    }

    // Create snippets.txt on first run so the user knows where data is stored
    public void createFileIfMissing() {
        if (!file.exists()) {
            try {
                file.createNewFile();
                System.out.println("Created new storage file: " + file.getName());
            } catch (IOException e) {
                System.out.println("Could not create storage file: " + e.getMessage());
            }
        }
    }

    public ArrayList<Snippet> loadSnippets() {
        ArrayList<Snippet> snippets = new ArrayList<>();

        if (!file.exists()) {
            return snippets;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            String title = "";
            String tags = "";
            String code = "";
            boolean readingCode = false;

            while ((line = reader.readLine()) != null) {
                if (line.equals(START_TAG)) {
                    title = "";
                    tags = "";
                    code = "";
                    readingCode = false;
                } else if (line.equals(END_TAG)) {
                    snippets.add(new Snippet(title, tags, code));
                    readingCode = false;
                } else if (readingCode) {
                    if (code.isEmpty()) {
                        code = line;
                    } else {
                        code = code + "\n" + line;
                    }
                } else if (line.startsWith("TITLE:")) {
                    title = line.substring(6);
                } else if (line.startsWith("TAGS:")) {
                    tags = line.substring(5);
                } else if (line.equals("CODE:")) {
                    readingCode = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read snippets file: " + e.getMessage());
        }

        return snippets;
    }

    public void saveSnippet(Snippet snippet) {
        // Passing true to FileWriter appends to the end of the file instead of erasing old snippets
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            writeOneSnippet(writer, snippet);
        } catch (IOException e) {
            System.out.println("Could not save snippet: " + e.getMessage());
        }
    }

    // Plain text files cannot delete lines in the middle directly, so delete rewrites the remaining snippets
    public void saveAllSnippets(ArrayList<Snippet> snippets) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
            for (int i = 0; i < snippets.size(); i++) {
                writeOneSnippet(writer, snippets.get(i));
            }
        } catch (IOException e) {
            System.out.println("Could not update snippets file: " + e.getMessage());
        }
    }

    private void writeOneSnippet(BufferedWriter writer, Snippet snippet) throws IOException {
        writer.write(START_TAG);
        writer.newLine();
        writer.write("TITLE:" + snippet.getTitle());
        writer.newLine();
        writer.write("TAGS:" + snippet.getTags());
        writer.newLine();
        writer.write("CODE:");
        writer.newLine();
        writer.write(snippet.getCode());
        writer.newLine();
        writer.write(END_TAG);
        writer.newLine();
    }
}