import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Reading a full line of text (String)
        System.out.println("Enter a sentence:");
        String text = scanner.nextLine();
        System.out.println("You entered: " + text);

        // 2. Reading an integer (int)
        System.out.println("Enter your age:");
        // Check if the next input is actually an integer to avoid errors
        if (scanner.hasNextInt()) {
            int age = scanner.nextInt();
            System.out.println("Age: " + age);
        } else {
            System.out.println("That was not a valid number.");
            scanner.next(); // Consume the invalid input
        }

        // 3. Reading a decimal number (double)
        System.out.println("Enter a price (e.g. 19.99):");
        if (scanner.hasNextDouble()) {
            double price = scanner.nextDouble();
            System.out.println("Price: " + price);
        }

        // IMPORTANT: nextInt() and nextDouble() do not consume the newline character created by pressing Enter.
        // If you want to read another line of text afterwards, you need to consume that leftover newline.
        scanner.nextLine(); 

        // 4. Reading a single word
        System.out.println("Enter your favorite color:");
        String color = scanner.next();
        System.out.println("Color: " + color);

        // Good practice: Close the scanner when done to release resources
        scanner.close();
    }
}
