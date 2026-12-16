package eventmanagement;

import eventmanagement.controller.EventController;
import eventmanagement.model.Event;
import eventmanagement.model.EventCatalog;
import eventmanagement.model.Participant;
import eventmanagement.observer.AuditLogger;
import eventmanagement.observer.ParticipantNotifier;
import eventmanagement.state.OpenState;
import eventmanagement.strategy.StaffPolicy;
import eventmanagement.strategy.StudentPolicy;
import eventmanagement.view.ConsoleView;


public class Main {

    public static void main(String[] args) {
        // --- MVC wiring ---
        EventCatalog catalog = new EventCatalog();
        ConsoleView view = new ConsoleView();
        EventController controller = new EventController(catalog, view);
        view.setController(controller);

        // --- Observers: created once and shared, so there is ONE audit log ---
        ParticipantNotifier notifier = new ParticipantNotifier();
        AuditLogger logger = new AuditLogger();

        setupSampleData(catalog, notifier, logger);
        printInitialData(catalog, view);

        runDemo(controller, catalog, view, logger);

        controller.start();
    }

    // ------------------------------------------------------------------
    // Sample data
    // ------------------------------------------------------------------
    private static void setupSampleData(EventCatalog catalog,
                                        ParticipantNotifier notifier,
                                        AuditLogger logger) {
        // State pattern: the initial state is injected, Event never creates it.
        Event workshop = new Event("E1", "Design Patterns Workshop", "2026-12-20", 2, new OpenState());
        Event seminar = new Event("E2", "Faculty Research Seminar", "2026-12-22", 1, new OpenState());

        // Observer pattern: two independent observers on every event.
        workshop.attach(notifier);
        workshop.attach(logger);
        seminar.attach(notifier);
        seminar.attach(logger);

        catalog.addEvent(workshop);
        catalog.addEvent(seminar);

        // Strategy pattern: each participant carries the policy of their category.
        catalog.addParticipant(new Participant("P1", "Ahmed", "ahmed@asu.edu.eg", false, new StudentPolicy()));
        catalog.addParticipant(new Participant("P2", "Sara", "sara@asu.edu.eg", false, new StudentPolicy()));
        catalog.addParticipant(new Participant("P3", "Mona", "mona@asu.edu.eg", false, new StudentPolicy()));
        catalog.addParticipant(new Participant("P4", "Dr. Khaled", "khaled@asu.edu.eg", true, new StaffPolicy()));
    }

    private static void printInitialData(EventCatalog catalog, ConsoleView view) {
        System.out.println("==========================================");
        System.out.println("            AVAILABLE DATA                ");
        System.out.println("==========================================");
        view.showEvents(catalog.getAllEvents());

        System.out.println("\n--- Available Participants ---");
        for (Participant p : catalog.getAllParticipants()) {
            String role = p.isStaff() ? "Staff" : "Student";
            System.out.printf("[%s] %s (%s) - %s%n", p.getId(), p.getName(), role, p.getEmail());
        }
    }

    // ------------------------------------------------------------------
    // Automatic demo: every step names the pattern it exercises.
    // Step titles describe WHAT is done, never the outcome, so they stay true
    // whatever the policies decide.
    // ------------------------------------------------------------------
    private static void runDemo(EventController controller, EventCatalog catalog,
                                ConsoleView view, AuditLogger logger) {
        banner("AUTOMATIC DEMO (E1 has 2 seats, E2 has 1 seat)");

        step(1, "Student Ahmed registers for E1",
                "Command, State (Open), Observer");
        controller.handleRegister("E1", "P1");

        step(2, "Student Sara registers for E1 (the last free seat)",
                "State (Open to Full when the last seat is taken), Observer");
        controller.handleRegister("E1", "P2");

        step(3, "Student Mona registers for E1",
                "State (Full: waiting list instead of a seat)");
        controller.handleRegister("E1", "P3");

        step(4, "Staff Dr. Khaled registers for E1 (after Mona)",
                "State (Full: waiting list), Strategy (StaffPolicy)");
        controller.handleRegister("E1", "P4");

        step(5, "Ahmed registers for E1 a second time",
                "Invalid case: duplicate registration");
        controller.handleRegister("E1", "P1");

        step(6, "View the E1 waiting list",
                "Iterator + Strategy (staff priority: Dr. Khaled is listed before Mona although he joined later)");
        controller.handleViewWaitlist("E1");

        step(7, "Ahmed cancels his registration for E1",
                "State (Full), Iterator (highest priority person promoted), Observer");
        controller.handleCancel("E1", "P1");

        step(8, "View all events",
                "MVC (Controller asks Model, View prints)");
        view.showEvents(catalog.getAllEvents());

        step(9, "Undo the last action (undo of Ahmed's cancellation)",
                "Command (CommandHistory.undoLast)");
        controller.handleUndo();

        step(10, "Ahmed cancels for E2, where he was never registered",
                "Invalid case: cancelling without a registration");
        controller.handleCancel("E2", "P1");

        step(11, "Cancel the whole event E2",
                "State (Open to Cancelled), Observer");
        controller.handleCancelEvent("E2");

        step(12, "Dr. Khaled tries to register for the cancelled event E2",
                "State (Cancelled rejects every request)");
        controller.handleRegister("E2", "P4");

        step(13, "Print the audit log",
                "Observer (AuditLogger recorded every change)");
        logger.printLog();

        banner("END OF AUTOMATIC DEMO - INTERACTIVE MENU FOLLOWS");
    }

    // ------------------------------------------------------------------
    // Output helpers
    // ------------------------------------------------------------------
    private static void banner(String text) {
        System.out.println("\n==========================================");
        System.out.println(text);
        System.out.println("==========================================");
    }

    private static void step(int number, String action, String pattern) {
        System.out.println("\n>>> STEP " + number + ": " + action);
        System.out.println("    [Pattern: " + pattern + "]");
    }
}