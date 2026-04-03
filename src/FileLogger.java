import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

public class FileLogger {
    public static void writeLog(String filename, String message) {
        PrintWriter writer = null;

        try {
            writer = new PrintWriter(new FileWriter(filename, true));

            writer.println("[" + new Date() + "] " + message);

            throw new RuntimeException("Simulated write error");

        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());

        } finally {
            /* Finally block always runs — even if an exception was thrown.
             Without finally, if an exception occurs before writer.close(), the file would stay open,
             causing memory leaks or file corruption. finally guarantees cleanup */
            if (writer != null) {
                writer.close();
            }
            System.out.println("Logger closed.");
        }
    }

    public static void main(String[] args) {
        try {
            writeLog("NewLog.txt", "Application started");
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}