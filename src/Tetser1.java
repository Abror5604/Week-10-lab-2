import java.util.Scanner;

public class Tetser1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String a = "";
        String b = "";

        while (true) {
            System.out.println("Enter two numbers to divide (to exit enter 'Exit'):");
            a = input.nextLine();
            b = input.nextLine();

            if (a.equals("Exit") || b.equals("Exit")) break;

            try {
                int result = Integer.parseInt(a) / Integer.parseInt(b);
                System.out.println(result);
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        input.close();
    }
}