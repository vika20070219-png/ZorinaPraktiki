package practice02.text;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoStringBuilder extends EditableText {
    private record EditCommand(String previous) {
        void undo(UndoStringBuilder builder) {
            builder.restore(previous);
        }
    }

    private final Deque<EditCommand> history = new ArrayDeque<>();

    @Override
    protected void afterEdit(String before, String after) {
        history.push(new EditCommand(before));
    }

    public boolean undo() {
        EditCommand command = history.poll();
        if (command == null) {
            return false;
        }
        command.undo(this);
        return true;
    }
}
