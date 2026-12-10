package practice02.text;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

public class ObservableStringBuilder extends EditableText {
    private final List<BiConsumer<String, String>> listeners = new ArrayList<>();

    public void addListener(BiConsumer<String, String> listener) {
        listeners.add(Objects.requireNonNull(listener));
    }

    public void removeListener(BiConsumer<String, String> listener) {
        listeners.remove(listener);
    }

    @Override
    protected void afterEdit(String before, String after) {
        for (BiConsumer<String, String> listener : List.copyOf(listeners)) {
            listener.accept(before, after);
        }
    }
}
