import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudentFileReader {
    public static void main(String[] args) {
        File file = new File("ListOfStudents.txt");
        int count = 0;

        System.out.printf("%-20s %-6s %s%n", "Name", "GPA", "Major");
        System.out.println("-".repeat(40));

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(" ");

                String name = parts[0] + " " + parts[1];
                String gpa  = parts[2];
                String major = parts[3];

                System.out.printf("%-20s %-6s %s%n", name, gpa, major);
                count++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: ListOfStudents.txt not found. Please run StudentFileWriter first.");
        }

        System.out.println("\nTotal students: " + count);
    }
}