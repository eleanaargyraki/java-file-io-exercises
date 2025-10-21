package gr.aueb.cf.ch9;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Copies a binary file to a new file with a random UUID in its name and displays metadata.
 * The new file is saved in the same directory as the original.
 */
public class BinaryFileCopy {
    public static void main(String[] args) {
        Path originalFileLocation = Paths.get("C:/tmp/");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Please insert file name (with extension, e.g., dummy.pdf):");
            String originalFileName = scanner.nextLine().trim();

            // Check for file extension
            String[] extensionParts = originalFileName.split("\\.");
            if (extensionParts.length < 2) {
                System.err.println("Invalid file name: No extension found.");
                return;
            }
            String extension = extensionParts[extensionParts.length - 1];

            Path originalFilePath = originalFileLocation.resolve(originalFileName);
            if (Files.notExists(originalFilePath) || !Files.isRegularFile(originalFilePath)) {
                System.err.println("File not found: " + originalFilePath);
                return;
            }

            String newFileName = UUID.randomUUID().toString().replace("-", "_") + "." + extension;
            Path copiedFilePath = originalFileLocation.resolve(newFileName);

            Files.copy(originalFilePath, copiedFilePath);

            System.out.println("File copy created.");
            System.out.println("Source file path: " + originalFilePath.toAbsolutePath());
            System.out.println("Copy file path: " + copiedFilePath.toAbsolutePath());
            System.out.println("File extension: " + extension);
        } catch (IOException e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}
