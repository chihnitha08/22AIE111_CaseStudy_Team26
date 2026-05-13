
import java.util.Scanner;

public class Admin {
    static int adminId = 1;
    static String name = "AdminUser";

    public static void addSchedule(String date, String timeSlot, int seats) {
        MuseumSystem.addSchedule(date, timeSlot, seats);
        System.out.println("Schedule added: " + date + " | " + timeSlot + " | Seats: " + seats);
    }

    public static void panel(Scanner sc) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Admin Panel ===");
            System.out.println("1. Add Schedule");
            System.out.println("2. View All Schedules");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter date (e.g. 2025-06-15): ");
                    String date = sc.nextLine();
                    System.out.print("Enter time slot (e.g. 10:00-12:00): ");
                    String slot = sc.nextLine();
                    System.out.print("Enter number of seats: ");
                    int seats = sc.nextInt();
                    sc.nextLine();
                    addSchedule(date, slot, seats);
                    break;
                case 2:
                    MuseumSystem.viewSchedule();
                    break;
                case 3:
                    running = false;
                    System.out.println("Admin logged out.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}