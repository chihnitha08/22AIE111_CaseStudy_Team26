import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Museum Ticket Booking System ===");

        while (running) {
            System.out.println("\nLogin as:");
            System.out.println("1. Admin");
            System.out.println("2. Visitor");
            System.out.println("3. Staff");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Admin.panel(sc);
                    break;
                case 2:
                    Visitor.panel(sc);
                    break;
                case 3:
                    Staff.panel(sc);
                    break;
                case 4:
                    running = false;
                    System.out.println("System exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}