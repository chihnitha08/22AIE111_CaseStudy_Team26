

import java.util.Scanner;

public class Staff {
    static int staffId = 1;
    static String name = "StaffUser";

    public static void validateTicket(int ticketId) {
        boolean valid = MuseumSystem.validateTicket(ticketId);
        if (valid) System.out.println("Entry Allowed.");
        else System.out.println("Entry Rejected.");
    }

    public static void panel(Scanner sc) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Staff Panel ===");
            System.out.println("1. Validate Ticket");
            System.out.println("2. Logout");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ticket ID: ");
                    int ticketId = sc.nextInt();
                    sc.nextLine();
                    validateTicket(ticketId);
                    break;
                case 2:
                    running = false;
                    System.out.println("Staff logged out.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}