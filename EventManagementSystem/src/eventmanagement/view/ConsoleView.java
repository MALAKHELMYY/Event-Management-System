package eventmanagement.view;

import eventmanagement.controller.EventController;
import eventmanagement.iterator.Waitlist;
import eventmanagement.model.Event;
import eventmanagement.model.Participant;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private EventController controller;
    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public void setController(EventController c) {
        this.controller = c;
    }

    public void showMenu() {
        System.out.println("\n==========================================");
        System.out.println("       EVENT MANAGEMENT SYSTEM MENU       ");
        System.out.println("==========================================");
        System.out.println("1. Create Event");
        System.out.println("2. Add Participant");
        System.out.println("3. Register Participant for Event");
        System.out.println("4. Cancel Participant Registration");
        System.out.println("5. Cancel Event");
        System.out.println("6. Undo Last Action");
        System.out.println("7. View All Events");
        System.out.println("8. View Event Waitlist");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    public String readInput() {
        return scanner.nextLine().trim();
    }

    public void showEvents(List<Event> events) {
        if (events == null || events.isEmpty()) {
            showMessage("No events available.");
            return;
        }
        System.out.println("\n--- All Events ---");
        for (Event e : events) {
            showEventDetails(e);
        }
    }

    public void showEventDetails(Event e) {
        if (e == null) {
            showError("Event not found.");
            return;
        }
        int registeredCount = (e.getRegistrations() != null) ? e.getRegistrations().size() : 0;
        int waitlistCount = (e.getWaitlist() != null) ? e.getWaitlist().size() : 0;

        System.out.printf("[%s] %s | Date: %s | Status: %s | Seats: %d/%d (Available: %d) | Waitlist: %d%n",
                e.getId(),
                e.getTitle(),
                e.getDate(),
                e.getStatusName(),
                registeredCount,
                e.getCapacity(),
                e.getAvailableSeats(),
                waitlistCount);
    }

    public void showWaitlist(Event e) {
        if (e == null) {
            showError("Event not found.");
            return;
        }
        Waitlist waitlist = e.getWaitlist();
        if (waitlist == null || waitlist.isEmpty()) {
            showMessage("Waitlist is empty for event: " + e.getTitle());
            return;
        }
        System.out.println("\n--- Priority Waitlist for: " + e.getTitle() + " ---");
        int position = 1;
        for (Participant p : waitlist) {
            String role = p.isStaff() ? "Staff" : "Student";
            System.out.printf("%d. [%s] %s (%s) - %s%n",
                    position++,
                    p.getId(),
                    p.getName(),
                    role,
                    p.getEmail());
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showError(String msg) {
        System.out.println("[ERROR] " + msg);
    }
}