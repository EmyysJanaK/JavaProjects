package FileCompressionTool.src.app;

import java.io.*;
import java.nio.file.*;

public class FileHandler {

    // Reads the entire content of a text file as a String
    public static String readFile(File file) throws IOException {
        return new String(Files.readAllBytes(file.toPath()));
    }

    // Writes a string content to a text file
    public static void writeFile(File file, String content) throws IOException {
        Files.write(file.toPath(), content.getBytes());
    }

    // Ensure that a directory exists
    public static void ensureDirectoryExists(String path) {
        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    // Get file name without extension
    public static String getFileNameWithoutExtension(File file) {
        String name = file.getName();
        int dotIndex = name.lastIndexOf('.');
        return (dotIndex == -1) ? name : name.substring(0, dotIndex);
    }
}

