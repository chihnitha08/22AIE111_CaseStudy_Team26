public abstract class MuseumSystem {

    private static String[] dates        = new String[100];
    private static String[] timeSlots    = new String[100];
    private static int[]    seats        = new int[100];
    private static int[]    ticketIds    = new int[100];
    private static String[] ticketDetails = new String[100];
    private static int ticketCounter  = 0;
    private static int scheduleCount  = 0;

    public abstract void panel(java.util.Scanner sc);

    public static void addSchedule(String date, String timeSlot, int seatCount) {
        for (int i = 0; i < scheduleCount; i++) {
            if (dates[i].equals(date) && timeSlots[i].equals(timeSlot)) {
                System.out.println("Schedule already exists for " + date + " " + timeSlot);
                return;
            }
        }
        dates[scheduleCount]     = date;
        timeSlots[scheduleCount] = timeSlot;
        seats[scheduleCount]     = seatCount;
        scheduleCount++;
    }

    public static void viewSchedule() {
        if (scheduleCount == 0) {
            System.out.println("No schedules available.");
            return;
        }
        System.out.println("Date         | Time Slot       | Available Seats");
        System.out.println("-------------|-----------------|----------------");
        for (int i = 0; i < scheduleCount; i++) {
            System.out.println(dates[i] + "  | " + timeSlots[i] + "  | " + seats[i]);
        }
    }

    public static int issueTicket(String visitorName, String date, String timeSlot, int count) {
        for (int i = 0; i < scheduleCount; i++) {
            if (dates[i].equals(date) && timeSlots[i].equals(timeSlot)) {
                if (seats[i] < count) return -1;
                seats[i] -= count;
                int id = 1000 + ticketCounter;
                ticketIds[ticketCounter]     = id;
                ticketDetails[ticketCounter] = "ID:" + id + " | " + visitorName
                        + " | " + date + " | " + timeSlot + " | Tickets:" + count;
                ticketCounter++;
                return id;
            }
        }
        return -2;
    }

    public static boolean validateTicket(int ticketId) {
        for (int i = 0; i < ticketCounter; i++) {
            if (ticketIds[i] == ticketId) {
                System.out.println("Valid Ticket: " + ticketDetails[i]);
                return true;
            }
        }
        System.out.println("Invalid Ticket ID: " + ticketId);
        return false;
    }
}