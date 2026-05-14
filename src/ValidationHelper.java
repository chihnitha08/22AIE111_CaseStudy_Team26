import java.util.Scanner;

public class ValidationHelper {

    public static String getValidDate(Scanner sc) {
        while (true) {
            System.out.print("Enter date (YYYY-MM-DD): ");
            String input = sc.nextLine().trim();

            // STEP 1 - Format structure check
            if (input.length() != 10 || input.charAt(4) != '-' || input.charAt(7) != '-') {
                System.out.println("Wrong format. Use YYYY-MM-DD (e.g. 2025-06-15)");
                continue;
            }

            // STEP 2 - All digits check
            boolean allDigits = true;
            for (int i = 0; i < input.length(); i++) {
                if (i == 4 || i == 7) continue;
                if (!Character.isDigit(input.charAt(i))) {
                    allDigits = false;
                    break;
                }
            }
            if (!allDigits) {
                System.out.println("Date must contain only numbers and dashes. Use YYYY-MM-DD");
                continue;
            }

            // STEP 3 - Parse year, month, day
            int year  = Integer.parseInt(input.substring(0, 4));
            int month = Integer.parseInt(input.substring(5, 7));
            int day   = Integer.parseInt(input.substring(8, 10));

            // STEP 4 - Valid year range
            if (year < 2026 || year > 2027) {
                System.out.println("Invalid year. Enter a year between 2026 and 2027.");
                continue;
            }

            // STEP 5 - Valid month range
            if (month < 1 || month > 12) {
                System.out.println("Invalid month. Month must be between 01 and 12.");
                continue;
            }

            // STEP 6 - Valid day range
            int maxDay = getMaxDay(year, month);
            if (day < 1 || day > maxDay) {
                System.out.println("Invalid day. Day must be between 01 and " + maxDay + " for this month.");
                continue;
            }

            // STEP 7 - Must be a future date
            java.time.LocalDate entered = java.time.LocalDate.of(year, month, day);
            if (!entered.isAfter(java.time.LocalDate.now())) {
                System.out.println("Date must be a future date. Today is " + java.time.LocalDate.now());
                continue;
            }

            return input;
        }
    }

    private static int getMaxDay(int year, int month) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) return 29;
                else return 28;
            default:
                return 30;
        }
    }

    public static String getValidTimeSlot(Scanner sc) {
        while (true) {
            System.out.print("Enter time slot (HH:MM-HH:MM): ");
            String input = sc.nextLine().trim();

            // STEP 1 - Format structure check
            if (input.length() != 11 || input.charAt(2) != ':' ||
                input.charAt(5) != '-' || input.charAt(8) != ':') {
                System.out.println("Wrong format. Use HH:MM-HH:MM (e.g. 09:00-17:00)");
                continue;
            }

            // STEP 2 - All digits check
            boolean allDigits = true;
            for (int i = 0; i < input.length(); i++) {
                if (i == 2 || i == 5 || i == 8) continue;
                if (!Character.isDigit(input.charAt(i))) {
                    allDigits = false;
                    break;
                }
            }
            if (!allDigits) {
                System.out.println("Time must contain only numbers, colons and dash.");
                continue;
            }

            // STEP 3 - Parse hours and minutes
            int startHour = Integer.parseInt(input.substring(0, 2));
            int startMin  = Integer.parseInt(input.substring(3, 5));
            int endHour   = Integer.parseInt(input.substring(6, 8));
            int endMin    = Integer.parseInt(input.substring(9, 11));

            // STEP 4 - Valid hour range (0-23)
            if (startHour > 23 || endHour > 23) {
                System.out.println("Invalid hour. Hour must be between 00 and 23.");
                continue;
            }

            // STEP 5 - Valid minute range (0-59)
            if (startMin > 59 || endMin > 59) {
                System.out.println("Invalid minutes. Minutes must be between 00 and 59.");
                continue;
            }

            // STEP 6 - End time must be after start time
            int startTotal = startHour * 60 + startMin;
            int endTotal   = endHour * 60 + endMin;

            if (endTotal <= startTotal) {
                System.out.println("End time must be after start time.");
                continue;
            }

            // STEP 7 - Museum hours check (09:00 to 17:00)
            if (startHour < 9) {
                System.out.println("Museum opens at 09:00. Start time must be 09:00 or later.");
                continue;
            }
            if (endHour > 17 || (endHour == 17 && endMin > 0)) {
                System.out.println("Museum closes at 17:00. End time must be 17:00 or earlier.");
                continue;
            }

            return input;
        }
    }

    public static int getValidTicketCount(Scanner sc) {
        while (true) {
            System.out.print("Number of tickets (max 500): ");
                int count = Integer.parseInt(sc.nextLine().trim());
                if (count < 1) {
                    System.out.println("At least 1 ticket must be there in slot");
                } else if (count > 500) {
                    System.out.println("Only 500 tickets can only be alloted per slot ");
                } else {
                    return count;
                }
        }
    }
}