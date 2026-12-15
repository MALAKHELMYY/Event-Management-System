package eventmanagement.observer;

import eventmanagement.model.Event;
import eventmanagement.model.Registration;

public class ParticipantNotifier implements EventObserver {

    @Override
    public void update(Event e, String message) {
        System.out.println("[NOTICE] " + e.getTitle() + ": " + message);

        for (Registration r : e.getRegistrations()) {
            System.out.println("   sent to " + r.getParticipant().getName());
        }
    }
}
