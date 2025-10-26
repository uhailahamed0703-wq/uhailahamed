import java.util.Scanner;
import java.util.Stack;

public class minibrowser {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choice = "";
        Stack<String> links = new Stack<>();

        do {
            System.out.println("\n===== MINI BROWSER =====");
            System.out.println("1. Enter the URL");
            System.out.println("2. Back to previous URL");
            System.out.println("3. Show the current URL");
            System.out.println("4. Show the history of URLs visited");
            System.out.println("5. Exit the program");
            System.out.print("Enter your choice (1-5): ");
            choice = input.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter URL: ");
                    String url = input.nextLine();
                    links.push(url);
                    System.out.println("URL added successfully!");
                    break;

                case "2":
                    if (links.size() > 1) {
                        links.pop();
                        System.out.println("Went back to previous URL: " + links.peek());
                    } else if (links.size() == 1) {
                        links.pop();
                        System.out.println("No previous URL. History is now empty.");
                    } else {
                        System.out.println("No URL to go back to!");
                    }
                    break;

                case "3":
                    if (!links.isEmpty()) {
                        System.out.println("Current URL: " + links.peek());
                    } else {
                        System.out.println("No current URL. History is empty.");
                    }
                    break;

                case "4":
                    if (!links.isEmpty()) {
                        System.out.println("History of visited URLs: " + links);
                    } else {
                        System.out.println("History is empty.");
                    }
                    break;

                case "5":
                    System.out.println("Exiting the mini browser... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                    break;
            }

        } while (!choice.equals("5"));

        input.close();
    }

}
