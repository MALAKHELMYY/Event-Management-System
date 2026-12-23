package eventmanagement.command;

public interface Command {
    void execute();
    void undo();
    String getDescription();
    boolean isSucceeded();
}
