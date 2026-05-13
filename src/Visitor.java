import java.util.Scanner;
public class Visitor {
    static int visitorId;
    static String name;

    public static void bookTicket(String date, String timeSlot, int count) {
        int result = MuseumSystem.issueTicket(name, date, timeSlot, count);
        if (result == -2) System.out.println("No schedule found for " + date + " " + timeSlot);
        else if (result == -1) System.out.println("Not enough seats available.");
        else System.out.println("Booking successful! Your Ticket ID: " + result);
    }

    public static void panel(Scanner sc) {
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        System.out.print("Enter your ID: ");
        visitorId = sc.nextInt();
        sc.nextLine();

        boolean running = true;
        while (running) {
            System.out.println("\n=== Visitor Panel ===");
            System.out.println("1. View Schedule");
            System.out.println("2. Book Ticket");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    MuseumSystem.viewSchedule();
                    break;
                case 2:
                    System.out.print("Enter date: ");
                    String date = sc.nextLine();
                    System.out.print("Enter time slot: ");
                    String slot = sc.nextLine();
                    System.out.print("Number of tickets: ");
                    int count = sc.nextInt();
                    sc.nextLine();
                    bookTicket(date, slot, count);
                    break;
                case 3:
                    running = false;
                    System.out.println("Visitor logged out.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}