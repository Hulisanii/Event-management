import java.util.ArrayList;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        printBanner();

        System.out.println("  Loading saved data...");
        ArrayList<Event> events = FileHandler.loadAll();
        System.out.println("  " + events.size() + " event(s) loaded from file.\n");

        EventManager eventManager = new EventManager(events, scanner);

        String staffName = promptStaffName(scanner);
        System.out.println("\n  Welcome, " + staffName + ". You are logged in as Staff.\n");

        boolean running = true;
        while (running) {
            displayMenu(staffName);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    eventManager.createEvent();
                    break;
                case "2":
                    eventManager.updateEvent();
                    break;
                case "3":
                    eventManager.cancelEvent();
                    break;
                case "4":
                    eventManager.viewAllEvents();
                    break;
                case "5":
                    eventManager.viewParticipantsAndWaitlist();
                    break;
                case "6":
                    eventManager.sortEvents();
                    break;
                case "0":
                    running = false;
                    System.out.println("\n  All data saved. Goodbye, " + staffName + ".");
                    break;
                default:
                    System.out.println("   Invalid option. Please enter a number from the menu.");
            }
            if (running) System.out.println();
        }
        scanner.close();
    }

    private static void displayMenu(String staffName) {
        System.out.println(" ");
        System.out.printf ("  STAFF MENU  %-29s║%n", "(" + staffName + ")");
        System.out.println(" ");
        System.out.println("  1.  Create Event");
        System.out.println("  2.  Update Event Details");
        System.out.println("  3.  Cancel Event");
        System.out.println("  4.  View All Events");
        System.out.println("  5.  View Participants & Waitlist");
        System.out.println("  6.  Sort Events");
        System.out.println(" ");
        System.out.println("  0.  Exit");
        System.out.println(" ");
        System.out.print  ("  Enter choice: ");
    }
    private static String promptStaffName(Scanner scanner) {
        String name;
        while (true) {
            System.out.print("  Enter your name: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) return name;
            System.out.println("   Name cannot be empty. Please try again.");
        }
    }
    private static void printBanner() {
        System.out.println("");
        System.out.println("     CAMPUS EVENT MANAGEMENT SYSTEM");
        System.out.println("     Section 2.2 — Event Management & State Control");
        System.out.println("     Richfield Graduate Institute of Technology");
        System.out.println("     PROGRAMMING 731");
        System.out.println(" ");
    }
}