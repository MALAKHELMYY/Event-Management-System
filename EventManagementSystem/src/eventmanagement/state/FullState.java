/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.state;

import eventmanagement.model.Event;
import eventmanagement.model.Participant;
import java.util.Iterator;

public class FullState implements EventState {

    @Override
    public void register(Event e, Participant p) {
        if (e.isRegistered(p)) {
            throw new IllegalStateException(p.getName() + " is already registered for " + e.getTitle());
        }
        if (e.getWaitlist().contains(p)) {
            throw new IllegalStateException(p.getName() + " is already on the waitlist for " + e.getTitle());
        }
        if (!p.getPolicy().isEligible(e)) {
            throw new IllegalStateException(p.getName() + " (" + p.getPolicy().getName()
                    + ") is not eligible for " + e.getTitle());
        }

        e.getWaitlist().add(p);
        e.notifyObservers(e.getTitle() + " is full: " + p.getName() + " added to the waitlist");
    }

    @Override
    public void cancel(Event e, Participant p) {
        if (!e.isRegistered(p) && e.getWaitlist().contains(p)) {
            e.getWaitlist().remove(p);
            e.notifyObservers(p.getName() + " left the waitlist for " + e.getTitle());
            return;
        }

        if (!e.isRegistered(p)) {
            throw new IllegalStateException(p.getName() + " is not registered for " + e.getTitle());
        }

        e.removeRegistration(p);
        e.notifyObservers(p.getName() + " cancelled their registration for " + e.getTitle());

        Iterator<Participant> it = e.getWaitlist().iterator();
        if (it.hasNext()) {
            Participant next = it.next();
            e.getWaitlist().remove(next);
            e.addRegistration(next);
            e.notifyObservers(next.getName() + " promoted from the waitlist to a seat in " + e.getTitle());
        } else {
            e.changeState(new OpenState());
            e.notifyObservers("A seat is now available in " + e.getTitle());
        }
    }

    @Override
    public String getStatusName() {
        return "Full";
    }
}