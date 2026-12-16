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
        EventCatalog catalog = new EventCatalog();
        ConsoleView view = new ConsoleView();
        EventController controller = new EventController(catalog, view);
        view.setController(controller);

        setupSampleData(catalog);
        printInitialData(catalog, view);

        controller.start();
    }

    private static void setupSampleData(EventCatalog catalog) {
        Event workshop = new Event("E1", "Design Patterns Workshop", "2026-12-20", 2, new OpenState());
        Event seminar = new Event("E2", "Faculty Research Seminar", "2026-12-22", 1, new OpenState());

        ParticipantNotifier notifier = new ParticipantNotifier();
        AuditLogger logger = new AuditLogger();
        workshop.attach(notifier);
        workshop.attach(logger);
        seminar.attach(notifier);
        seminar.attach(logger);

        catalog.addEvent(workshop);
        catalog.addEvent(seminar);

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

    @SuppressWarnings("unused")
    private static void runDemo(EventController controller) {
        controller.handleRegister("E1", "P1");
        controller.handleRegister("E1", "P2");
        controller.handleRegister("E1", "P3");
        controller.handleRegister("E1", "P4");
        controller.handleCancel("E1", "P1");
        controller.handleUndo();
    }
}