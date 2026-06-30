
package util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    // Create file if not exists
    public static void createFileIfNotExists(String filePath) {

        try {

            Path path = Paths.get(filePath);

            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            if (!Files.exists(path)) {
                Files.createFile(path);
            }

        } catch (IOException e) {
            System.out.println("Unable to create file : " + filePath);
        }

    }

    // Write text
    public static void write(String filePath, String text) {

        createFileIfNotExists(filePath);

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filePath))) {

            writer.write(text);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // Append text
    public static void append(String filePath, String text) {

        createFileIfNotExists(filePath);

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filePath, true))) {

            writer.write(text);
            writer.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // Read complete file
    public static String read(String filePath) {

        createFileIfNotExists(filePath);

        StringBuilder builder = new StringBuilder();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                builder.append(line)
                        .append(System.lineSeparator());

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return builder.toString();
    }

    // Read file as List
    public static List<String> readLines(String filePath) {

        createFileIfNotExists(filePath);

        List<String> lines = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                lines.add(line);

            }

        } catch (IOException e) {

            e.printStackTrace();

        }

        return lines;

    }

    // Clear file
    public static void clear(String filePath) {

        write(filePath, "");

    }

    // Delete file
    public static boolean delete(String filePath) {

        File file = new File(filePath);

        return file.exists() && file.delete();

    }

}