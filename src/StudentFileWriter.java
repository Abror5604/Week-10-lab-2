import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

public class StudentFileWriter {
    public static void main(String[] args) {
        File file = new File("ListOfStudents.txt");

        if (file.exists()) {
            System.out.println("Warning: File already exists. It will be overwritten.");
        }

        try (PrintWriter writer = new PrintWriter(file)) {
            writer.println("Ali Karimov 3.85 ComputerScience");
            writer.println("Abror Omonboyev 3.50 Mathematics");
            writer.println("Navkarbek Xolmuminov 3.90 Physics");
            writer.println("Shukrullo Turdaliyev 3.20 Biology");
            writer.println("Sulaymonov Shaxriyor 3.75 Engineering");

            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}