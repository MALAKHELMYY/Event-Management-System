package eventmanagement.controller;

import eventmanagement.command.CancelCommand;
import eventmanagement.command.CommandHistory;
import eventmanagement.command.RegisterCommand;
import eventmanagement.model.Event;
import eventmanagement.model.EventCatalog;
import eventmanagement.model.Participant;
import eventmanagement.view.ConsoleView;
import eventmanagement.observer.AuditLogger;
import eventmanagement.observer.ParticipantNotifier;
import eventmanagement.state.OpenState;
import eventmanagement.strategy.RegistrationPolicy;
import eventmanagement.strategy.StaffPolicy;
import eventmanagement.strategy.StudentPolicy;
public class EventController {
    private final EventCatalog catalog;
    private final CommandHistory history;
    private final ConsoleView view;

    public EventController(EventCatalog catalog, ConsoleView view) {
        this(catalog, new CommandHistory(), view);
    }

    public EventController(EventCatalog catalog, CommandHistory history, ConsoleView view) {
        this.catalog = catalog;
        this.history = history;
        this.view = view;
    }

    public void start() {
        boolean running = true;
        while (running) {
            view.showMenu();
            String choice = view.readInput();

            switch (choice) {
                case "1":
                    promptCreateEvent();
                    break;
                case "2":
                    promptAddParticipant();
                    break;
                case "3":
                    promptRegister();
                    break;
                case "4":
                    promptCancel();
                    break;
                case "5":
                    promptCancelEvent();
                    break;
                case "6":
                    handleUndo();
                    break;
                case "7":
                    handleViewEvents();
                    break;
                case "8":
                    promptViewWaitlist();
                    break;
                case "0":
                    view.showMessage("Exiting Event Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    view.showError("Invalid option. Please choose a number from the menu.");
                    break;
            }
        }
    }

    // =====================================================
    // PUBLIC HANDLERS (MATCHING UML)
    // =====================================================

    public void handleCreateEvent(String id, String title, String date, int capacity) {
        if (id == null || id.isEmpty() || title == null || title.isEmpty()) {
            view.showError("Event ID and title cannot be empty.");
            return;
        }
        if (capacity <= 0) {
            view.showError("Capacity must be greater than 0.");
            return;
        }
        if (catalog.getEvent(id) != null) {
            view.showError("An event with ID '" + id + "' already exists.");
            return;
        }

      Event event = new Event(id, title, date, capacity, new OpenState());
        event.attach(new ParticipantNotifier());
        event.attach(new AuditLogger());
        catalog.addEvent(event);
        view.showMessage("Event created: " + title + " [" + id + "]");
    }

    public void handleAddParticipant(String id, String name, String email, boolean staff) {
        if (id == null || id.isEmpty() || name == null || name.isEmpty()) {
            view.showError("Participant ID and name cannot be empty.");
            return;
        }
        if (catalog.getParticipant(id) != null) {
            view.showError("A participant with ID '" + id + "' already exists.");
            return;
        }
        RegistrationPolicy policy = staff ? new StaffPolicy() : new StudentPolicy();
        Participant participant = new Participant(id, name, email, staff, policy);
        catalog.addParticipant(participant);
        view.showMessage("Participant added: " + name + " [" + id + "]");
    }

    public void handleRegister(String eventId, String participantId) {
        Event event = catalog.getEvent(eventId);
        if (event == null) {
            view.showError("Event not found: " + eventId);
            return;
        }

        Participant participant = catalog.getParticipant(participantId);
        if (participant == null) {
            view.showError("Participant not found: " + participantId);
            return;
        }

        try {
            RegisterCommand cmd = new RegisterCommand(event, participant);
            history.run(cmd);
            if (cmd.isSucceeded()) {
                view.showMessage("Success: " + cmd.getDescription());
            } else {
                view.showError("Registration rejected for " + participant.getName() + " on " + event.getTitle() + ".");
            }
        } catch (Exception ex) {
            view.showError("Registration failed: " + ex.getMessage());
        }
    }

    public void handleCancel(String eventId, String participantId) {
        Event event = catalog.getEvent(eventId);
        if (event == null) {
            view.showError("Event not found: " + eventId);
            return;
        }

        Participant participant = catalog.getParticipant(participantId);
        if (participant == null) {
            view.showError("Participant not found: " + participantId);
            return;
        }

        try {
            CancelCommand cmd = new CancelCommand(event, participant);
            history.run(cmd);
            if (cmd.isSucceeded()) {
                view.showMessage("Success: " + cmd.getDescription());
            } else {
                view.showError("Cancellation rejected (participant may not be registered or event is cancelled).");
            }
        } catch (Exception ex) {
            view.showError("Cancellation failed: " + ex.getMessage());
        }
    }

    public void handleCancelEvent(String eventId) {
        Event event = catalog.getEvent(eventId);
        if (event == null) {
            view.showError("Event not found: " + eventId);
            return;
        }

        try {
            event.cancelEvent();
            view.showMessage("Event cancelled: " + event.getTitle() + " [" + eventId + "]");
        } catch (Exception ex) {
            view.showError("Could not cancel event: " + ex.getMessage());
        }
    }

    public void handleUndo() {
        if (history.isEmpty()) {
            view.showMessage("Nothing to undo.");
            return;
        }

        try {
            history.undoLast();
            view.showMessage("Last action undone.");
        } catch (Exception ex) {
            view.showError("Undo failed: " + ex.getMessage());
        }
    }

    public void handleViewEvents() {
        view.showEvents(catalog.getAllEvents());
    }

    public void handleViewWaitlist(String eventId) {
        Event event = catalog.getEvent(eventId);
        if (event == null) {
            view.showError("Event not found: " + eventId);
            return;
        }
        view.showWaitlist(event);
    }

    // =====================================================
    // PRIVATE INPUT HELPERS FOR CONSOLE MENU
    // =====================================================

    private void promptCreateEvent() {
        view.showMessage("Enter Event ID: ");
        String id = view.readInput();
        view.showMessage("Enter Event Title: ");
        String title = view.readInput();
        view.showMessage("Enter Event Date (e.g., 2026-12-20): ");
        String date = view.readInput();
        view.showMessage("Enter Capacity: ");
        String capacityStr = view.readInput();

        try {
            int capacity = Integer.parseInt(capacityStr);
            handleCreateEvent(id, title, date, capacity);
        } catch (NumberFormatException ex) {
            view.showError("Capacity must be a valid integer.");
        }
    }

    private void promptAddParticipant() {
        view.showMessage("Enter Participant ID: ");
        String id = view.readInput();
        view.showMessage("Enter Participant Name: ");
        String name = view.readInput();
        view.showMessage("Enter Participant Email: ");
        String email = view.readInput();
        view.showMessage("Is Staff? (yes/no): ");
        String staffInput = view.readInput().toLowerCase();

        boolean staff = staffInput.equals("yes") || staffInput.equals("y") || staffInput.equals("true");
        handleAddParticipant(id, name, email, staff);
    }

    private void promptRegister() {
        view.showMessage("Enter Event ID: ");
        String eventId = view.readInput();
        view.showMessage("Enter Participant ID: ");
        String participantId = view.readInput();
        handleRegister(eventId, participantId);
    }

    private void promptCancel() {
        view.showMessage("Enter Event ID: ");
        String eventId = view.readInput();
        view.showMessage("Enter Participant ID: ");
        String participantId = view.readInput();
        handleCancel(eventId, participantId);
    }

    private void promptCancelEvent() {
        view.showMessage("Enter Event ID to cancel: ");
        String eventId = view.readInput();
        handleCancelEvent(eventId);
    }

    private void promptViewWaitlist() {
        view.showMessage("Enter Event ID: ");
        String eventId = view.readInput();
        handleViewWaitlist(eventId);
    }
}