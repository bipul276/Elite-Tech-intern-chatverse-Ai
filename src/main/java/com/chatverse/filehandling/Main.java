package com.chatverse.filehandling;

import java.io.*;
import java.nio.file.*;

/**
 * Task 1: File Handling Utility
 * This program demonstrates basic file operations in Java:
 * - Reading from a text file
 * - Writing to a text file
 * - Modifying file content
 */
public class Main {
    public static void main(String[] args) {
        String inputFile = "sample.txt";
        String outputFile = "output.txt";

        try {
            // Step 1: Create a sample input file if it doesn't exist
            if (!Files.exists(Paths.get(inputFile))) {
                String sampleContent = "Hello, this is a sample text file.\nIt contains multiple lines.\nWe will modify this content.";
                Files.writeString(Paths.get(inputFile), sampleContent);
                System.out.println("Created sample input file: " + inputFile);
            }

            // Step 2: Read the file
            System.out.println("Reading from file: " + inputFile);
            String content = Files.readString(Paths.get(inputFile));
            System.out.println("Original content:");
            System.out.println(content);
            System.out.println();

            // Step 3: Modify the content (e.g., convert to uppercase)
            String modifiedContent = content.toUpperCase();
            System.out.println("Modified content (uppercase):");
            System.out.println(modifiedContent);
            System.out.println();

            // Step 4: Write the modified content to a new file
            Files.writeString(Paths.get(outputFile), modifiedContent);
            System.out.println("Written modified content to: " + outputFile);

            // Step 5: Read and display the output file to verify
            String outputContent = Files.readString(Paths.get(outputFile));
            System.out.println("Verification - Content of output file:");
            System.out.println(outputContent);

        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}