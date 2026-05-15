import java.io.*;

public class FileCopy {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java FileCopy <source.txt> <destination.txt>");
            return;
        }

        String sourceFile = args[0];
        String destFile = args[1];

        // 1. Create source file and write five lines
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(sourceFile))) {
            for (int i = 1; i <= 5; i++) {
                writer.write("This is line number " + i);
                writer.newLine();
            }
            System.out.println("Source file created: " + sourceFile);
        } catch (IOException e) {
            System.out.println("Error creating source file: " + e.getMessage());
            return;
        }

        // 2. Copy source to destination
        try (BufferedReader reader = new BufferedReader(new FileReader(sourceFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(destFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Contents copied to: " + destFile);
        } catch (IOException e) {
            System.out.println("Error during copy: " + e.getMessage());
            return;
        }

        // 3. Display the destination file
        System.out.println("\nContents of " + destFile + ":");
        try (BufferedReader reader = new BufferedReader(new FileReader(destFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading destination file: " + e.getMessage());
        }
    }
}