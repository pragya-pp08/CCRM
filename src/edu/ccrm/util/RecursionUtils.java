// RecursionUtils.java
package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;

public class RecursionUtils {

    // Recursively find all files with specific extension
    public static List<Path> findFilesByExtension(Path startDir, String extension) throws IOException {
        List<Path> result = new ArrayList<>();
        findFilesRecursive(startDir, extension, result);
        return result;
    }

    private static void findFilesRecursive(Path dir, String extension, List<Path> result) throws IOException {
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path entry : stream) {
                if (Files.isDirectory(entry)) {
                    findFilesRecursive(entry, extension, result);
                } else if (entry.toString().toLowerCase().endsWith(extension.toLowerCase())) {
                    result.add(entry);
                }
            }
        }
    }

    // Recursive directory size calculation
    public static long calculateDirectorySize(Path dir) {
        try {
            return Files.walk(dir)
                    .filter(Files::isRegularFile)
                    .mapToLong(RecursionUtils::getFileSizeSafe)
                    .sum();
        } catch (IOException e) {
            System.out.println("Error calculating directory size: " + e.getMessage());
            return 0;
        }
    }

    private static long getFileSizeSafe(Path file) {
        try {
            return Files.size(file);
        } catch (IOException e) {
            return 0;
        }
    }

    // Recursive file search by name pattern
    public static List<Path> searchFiles(Path startDir, String pattern) throws IOException {
        List<Path> results = new ArrayList<>();
        searchFilesRecursive(startDir, pattern, results);
        return results;
    }

    private static void searchFilesRecursive(Path dir, String pattern, List<Path> results) throws IOException {
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path entry : stream) {
                if (Files.isDirectory(entry)) {
                    searchFilesRecursive(entry, pattern, results);
                } else if (entry.getFileName().toString().toLowerCase().contains(pattern.toLowerCase())) {
                    results.add(entry);
                }
            }
        }
    }
}
