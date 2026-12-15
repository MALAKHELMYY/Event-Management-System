package eventmanagement.strategy;


import eventmanagement.model.Event;

public class StaffPolicy implements RegistrationPolicy {

    @Override
    public boolean isEligible(Event e) {
        return true;
    }

    @Override
    public int getPriority() {
        return 1;
    }

    @Override
    public String getName() {
        return "Staff";
    }
}
