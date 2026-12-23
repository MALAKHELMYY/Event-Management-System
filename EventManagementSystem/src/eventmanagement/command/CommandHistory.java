package eventmanagement.command;

import java.util.Stack;

public class CommandHistory {
    private final Stack<Command> undoStack;

    public CommandHistory() {
        this.undoStack = new Stack<>();
    }

    public void run(Command c) {
    if (c == null) {
        return;
    }

    c.execute();

    if (c.isSucceeded()) {
        undoStack.push(c);
    }
}

    public void undoLast() {
        if (!isEmpty()) {
            Command last = undoStack.pop();
            last.undo();
        }
    }

    public boolean isEmpty() {
        return undoStack.isEmpty();
    }
}
