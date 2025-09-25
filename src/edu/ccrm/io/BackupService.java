// BackupService.java
package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BackupService {

    public void createBackup(String sourceFolder, String backupBasePath) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String backupFolderName = "backup_" + timestamp;
        Path backupPath = Paths.get(backupBasePath, backupFolderName);

        // Create backup directory
        Files.createDirectories(backupPath);

        // Copy all files from source to backup
        Path sourcePath = Paths.get(sourceFolder);
        if (!Files.exists(sourcePath)) {
            Files.createDirectories(sourcePath);
        }

        try (var stream = Files.walk(sourcePath)) {
            stream.forEach(source -> {
                try {
                    Path target = backupPath.resolve(sourcePath.relativize(source));
                    if (Files.isDirectory(source)) {
                        Files.createDirectories(target);
                    } else {
                        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
                    }
                } catch (IOException e) {
                    System.out.println("❌ Error backing up file: " + source);
                }
            });
        }

        System.out.println("✅ Backup created: " + backupPath);

        // Demonstrate recursion by calculating backup size
        long totalSize = calculateFolderSize(backupPath);
        System.out.println("📊 Backup size: " + totalSize + " bytes (" + (totalSize / 1024) + " KB)");
    }

    // Recursive method to calculate folder size
    private long calculateFolderSize(Path folder) {
        try {
            return Files.walk(folder)
                    .filter(Files::isRegularFile)
                    .mapToLong(this::getFileSize)
                    .sum();
        } catch (IOException e) {
            System.out.println("❌ Error calculating folder size: " + e.getMessage());
            return 0;
        }
    }

    private long getFileSize(Path file) {
        try {
            return Files.size(file);
        } catch (IOException e) {
            return 0;
        }
    }

    // Recursive directory listing with depth
    public void listBackupFiles(String backupPath, int maxDepth) throws IOException {
        Path path = Paths.get(backupPath);
        if (!Files.exists(path)) {
            System.out.println("❌ Backup path not found: " + backupPath);
            return;
        }

        System.out.println("📁 Backup files (max depth: " + maxDepth + "):");
        listFilesRecursive(path, 0, maxDepth);
    }

    private void listFilesRecursive(Path path, int currentDepth, int maxDepth) {
        if (currentDepth > maxDepth) return;

        try (var stream = Files.list(path)) {
            stream.forEach(file -> {
                String indent = "  ".repeat(currentDepth);
                String type = Files.isDirectory(file) ? "[DIR] " : "[FILE]";
                System.out.println(indent + type + " " + file.getFileName());

                if (Files.isDirectory(file) && currentDepth < maxDepth) {
                    listFilesRecursive(file, currentDepth + 1, maxDepth);
                }
            });
        } catch (IOException e) {
            System.out.println("❌ Error listing files: " + e.getMessage());
        }
    }
}