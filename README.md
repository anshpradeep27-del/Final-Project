# Code Snippet Manager CLI

A simple Java command-line tool to save, tag, and search reusable code snippets locally.

## The Problem
When working on programming labs, students frequently waste time hunting through old assignments just to find basic code templates and syntax. This project solves that problem by providing a simple, local command-line tool where users can instantly save, tag, and search their favorite code snippets.

## How It Works
`Main.java` runs a text menu in the terminal using `Scanner`. Each code snippet is stored as a `Snippet` object (title, tags, and code), and `SnippetFileHandler.java` reads and writes those snippets to a local plain-text file called `snippets.txt`.

![System Diagram](docs/system-diagram.svg)

## Tech Stack
- **Programming Language:** Java (Standard JDK)
- **Libraries:** Standard Java libraries only (`java.util.Scanner`, `java.util.ArrayList`, `java.io.BufferedReader`, `java.io.BufferedWriter`, `java.io.File`)
- **Data Storage:** Local plain-text file (`snippets.txt`) using divider lines
- **External Tools / Dependencies:** None

## Setup & Usage
(Final setup instructions and example output will be added once the app is complete.)

## Roadmap
- [x] Step 1: Set up Git repo, environment, and initial project design docs
- [ ] Step 2: Write file handler module for local text file storage (`snippets.txt`)
- [ ] Step 3: Build main CLI menu loop and Scanner user input handler
- [ ] Step 4: Implement snippet creation and saving feature (title, tags, code)
- [ ] Step 5: Implement keyword and tag search functionality
- [ ] Step 6: Add file auto-creation handling and finish README documentation
- [ ] Feature Branch: Add delete-snippet feature with confirmation prompt

## Demo
[Video Demonstration](https://youtu.be/PCXoOHrHPNg)