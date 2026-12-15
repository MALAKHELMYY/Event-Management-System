package eventmanagement.strategy;

import eventmanagement.model.Event;

public class StudentPolicy implements RegistrationPolicy {

    @Override
    public boolean isEligible(Event e) {
        return true;        // students can join any event
    }

    @Override
    public int getPriority() {
        return 2;           // goes after staff (1)
    }

    @Override
    public String getName() {
        return "Student";
    }
}
