package eventmanagement.state;

import eventmanagement.model.Event;
import eventmanagement.model.Participant;

public class OpenState implements EventState {

    @Override
    public void register(Event e, Participant p) {
        if (e.isRegistered(p)) {
            throw new IllegalStateException(p.getName() + " is already registered for " + e.getTitle());
        }
        if (e.getWaitlist().contains(p)) {
            throw new IllegalStateException(p.getName() + " is already on the waitlist for " + e.getTitle());
        }

        if (p.getPolicy().isEligible(e)) {
            e.addRegistration(p);
            e.notifyObservers(p.getName() + " registered for " + e.getTitle());

            if (!e.hasSeats()) {
                e.changeState(new FullState());
                e.notifyObservers(e.getTitle() + " is now FULL");
            }
        } else {
            e.getWaitlist().add(p);
            e.notifyObservers(p.getName() + " (" + p.getPolicy().getName()
                    + ") is not eligible for a direct seat: added to the waitlist for " + e.getTitle());
        }
    }

    @Override
    public void cancel(Event e, Participant p) {
        if (e.isRegistered(p)) {
            e.removeRegistration(p);
            e.notifyObservers(p.getName() + " cancelled their registration for " + e.getTitle());
        } else if (e.getWaitlist().contains(p)) {
            e.getWaitlist().remove(p);
            e.notifyObservers(p.getName() + " left the waitlist for " + e.getTitle());
        } else {
            throw new IllegalStateException(p.getName() + " is not registered for " + e.getTitle());
        }
    }

    @Override
    public String getStatusName() {
        return "Open";
    }
}