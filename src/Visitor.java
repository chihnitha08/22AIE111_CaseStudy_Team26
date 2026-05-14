import java.util.Scanner;

public class Visitor extends MuseumSystem {   

    private static String name;

    private static void bookTicket(String date, String timeSlot, int count) {
        int result = issueTicket(name, date, timeSlot, count);
        if      (result == -2) System.out.println("No schedule found for " + date + " " + timeSlot);
        else if (result == -1) System.out.println("Not enough seats available.");
        else                   System.out.println("Booking successful! Your Ticket ID: " + result);
    }

    @Override
    public void panel(Scanner sc) {
        System.out.print("Enter your name: ");
        name = sc.nextLine();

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
                    viewSchedule();
                    break;
                case 2:
                    String date = ValidationHelper.getValidDate(sc);
                    String slot = ValidationHelper.getValidTimeSlot(sc);
                    System.out.println("Enter number of tickets to book:");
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