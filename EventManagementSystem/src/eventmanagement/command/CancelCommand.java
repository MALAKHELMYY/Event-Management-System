package eventmanagement.command;

import eventmanagement.model.Event;
import eventmanagement.model.Participant;

public class CancelCommand implements Command {
    private final Event event;
    private final Participant participant;
    private boolean succeeded;

    public CancelCommand(Event event, Participant participant) {
        this.event = event;
        this.participant = participant;
        this.succeeded = false;
    }

    @Override
    public void execute() {
        boolean wasRegistered = event.isRegistered(participant);

        event.cancel(participant);

        this.succeeded = wasRegistered && !event.isRegistered(participant);
    }

    @Override
    public void undo() {
        if (!succeeded) {
            return;
        }
        event.register(participant);
    }

    @Override
    public String getDescription() {
        return "Cancel registration of " + participant.getName() + " from " + event.getTitle();
    }

    public boolean isSucceeded() {
        return succeeded;
    }
}