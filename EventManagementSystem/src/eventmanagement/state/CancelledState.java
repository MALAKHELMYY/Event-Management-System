package eventmanagement.state;

import eventmanagement.model.Event;
import eventmanagement.model.Participant;

public class CancelledState implements EventState {

    @Override
    public void register(Event e, Participant p) {
        throw new IllegalStateException("Cannot register: " + e.getTitle() + " has been cancelled");
    }

    @Override
    public void cancel(Event e, Participant p) {
        throw new IllegalStateException("Cannot cancel: " + e.getTitle() + " has been cancelled");
    }

    @Override
    public String getStatusName() {
        return "Cancelled";
    }
}