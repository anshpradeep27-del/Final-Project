# Code Snippet Manager CLI

A simple Java command-line tool to save, tag, search, and delete reusable code snippets locally.

## The Problem
When working on programming labs, students frequently waste time hunting through old assignments just to find basic code templates and syntax. This project solves that problem by providing a simple, local command-line tool where users can instantly save, tag, and search their favorite code snippets.

## How It Works
The program is split into three Java classes inside `src/`:
- **`Main.java`** runs the interactive terminal menu loop using `Scanner` and handles user input safely.
- **`Snippet.java`** stores each snippet's title, tags, and multi-line code, and handles case-insensitive search matching.
- **`SnippetFileHandler.java`** reads and writes snippets to a local plain-text file (`snippets.txt`) using `===SNIPPET===` and `===END===` divider lines so code blocks containing commas and multiple lines stay intact.

![System Diagram](docs/system-diagram.svg)

## Tech Stack
- **Programming Language:** Java (Standard JDK)
- **Libraries:** Standard Java libraries only (`java.util.Scanner`, `java.util.ArrayList`, `java.io.BufferedReader`, `java.io.BufferedWriter`, `java.io.File`)
- **Data Storage:** Local plain-text file (`snippets.txt`) using block divider lines
- **External Tools / Dependencies:** None

## Setup & Usage

### Prerequisites
- Java Development Kit (JDK 11 or higher) installed (`javac -version` and `java -version` available in your terminal)
- Git

### How to Run
```bash
git clone [https://github.com/anshpradeep27-del/Final-Project.git](https://github.com/anshpradeep27-del/Final-Project.git)
cd Final-Project
javac src/Main.java src/Snippet.java src/SnippetFileHandler.java
java -cp src Main
```

On the first run, the program automatically creates `snippets.txt` in the project root directory.

### Example Input & Output
```text
Created new storage file: snippets.txt

=== Code Snippet Manager ===
1. Add a snippet
2. Search snippets
3. View all snippets
4. Delete a snippet
5. Exit
Enter your choice: 1
Enter title: For Loop
Enter tags (example: java, loop, array): java, loop
Enter your code (type END on a new line when done):
for (int i = 0; i < 10; i++) {
    System.out.println(i);
}
END
Snippet saved!

=== Code Snippet Manager ===
1. Add a snippet
2. Search snippets
3. View all snippets
4. Delete a snippet
5. Exit
Enter your choice: 2
Enter keyword or tag to search: loop

[1] For Loop | Tags: java, loop
----------------------------------------
for (int i = 0; i < 10; i++) {
    System.out.println(i);
}
----------------------------------------
```

## Roadmap
- [x] Step 1: Set up Git repo, environment, and initial project design docs
- [x] Step 2: Write file handler module for local text file storage (`snippets.txt`)
- [x] Step 3: Build main CLI menu loop and Scanner user input handler
- [x] Step 4: Implement snippet creation and saving feature (title, tags, code)
- [x] Step 5: Implement keyword and tag search functionality
- [x] Step 6: Add file auto-creation handling and finish README documentation
- [x] Schedule Feature (`feature-delete-snippet` branch): Add delete-snippet feature with confirmation prompt
- [ ] Future: Edit existing snippets directly from the terminal
- [ ] Future: Copy search results straight to the system clipboard
- [ ] Future: Filter and list all unique tags

## Demo
[Watch the Video Walkthrough](https://youtu.be/PCXoOHrHPNg)