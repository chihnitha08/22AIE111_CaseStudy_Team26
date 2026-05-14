import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc      = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Museum Ticket Booking System ===");

        while (running) {
            System.out.println("\nLogin as:");
            System.out.println("1. Admin");
            System.out.println("2. Visitor");
            System.out.println("3. Staff");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (1-4) only.");
                continue;
            }

            MuseumSystem user = null;

            switch (choice) {
                case 1: user = new Admin();   break;
                case 2: user = new Visitor(); break;
                case 3: user = new Staff();   break;
                case 4:
                    running = false;
                    System.out.println("System exiting.");
                    continue;
                default:
                    System.out.println("Invalid choice.");
                    continue;
            }

            user.panel(sc);   // Admin.panel / Visitor.panel / Staff.panel
        }

        sc.close();
    }
}