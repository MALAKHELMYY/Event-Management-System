package eventmanagement.observer;

import eventmanagement.model.Event;
import java.util.ArrayList;
import java.util.List;

public class AuditLogger implements EventObserver {

    private final List<String> log = new ArrayList<>();

    @Override
    public void update(Event e, String message) {
        log.add(e.getTitle() + ": " + message);
    }

    public List<String> getLog() {
        return new ArrayList<>(log);
    }

    public void printLog() {
        System.out.println("--- Audit Log ---");
        for (String entry : log) {
            System.out.println(entry);
        }
    }
}
