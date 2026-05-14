import java.util.Scanner;

public class Admin extends MuseumSystem {  

    static int    adminId = 1;
    static String name    = "AdminUser";

    private static void add(String date, String timeSlot, int tickets) {
        addSchedule(date, timeSlot, tickets);
        System.out.println("Schedule added: " + date + " | " + timeSlot + " | Tickets: " + tickets);
    }

    @Override
    public void panel(Scanner sc) {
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
                    String date    = ValidationHelper.getValidDate(sc);
                    String slot    = ValidationHelper.getValidTimeSlot(sc);
                    int    tickets = ValidationHelper.getValidTicketCount(sc);
                    add(date, slot, tickets);
                    break;
                case 2:
                    viewSchedule();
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