package eventmanagement.command;

import eventmanagement.model.Event;
import eventmanagement.model.Participant;

public class RegisterCommand implements Command {
    private final Event event;
    private final Participant participant;
    private boolean succeeded;

    public RegisterCommand(Event event, Participant participant) {
        this.event = event;
        this.participant = participant;
        this.succeeded = false;
    }

    @Override
    public void execute() {
        boolean wasRegistered = event.isRegistered(participant);
        boolean wasWaitlisted = event.getWaitlist() != null && event.getWaitlist().contains(participant);

        event.register(participant);

        boolean nowRegistered = event.isRegistered(participant);
        boolean nowWaitlisted = event.getWaitlist() != null && event.getWaitlist().contains(participant);

        this.succeeded = (!wasRegistered && nowRegistered) || (!wasWaitlisted && nowWaitlisted);
    }

    @Override
    public void undo() {
        if (!succeeded) {
            return;
        }
        if (event.isRegistered(participant)) {
            event.cancel(participant);
        } else if (event.getWaitlist() != null && event.getWaitlist().contains(participant)) {
            event.getWaitlist().remove(participant);
        }
    }

    @Override
    public String getDescription() {
        return "Register " + participant.getName() + " for " + event.getTitle();
    }

    public boolean isSucceeded() {
        return succeeded;
    }
}