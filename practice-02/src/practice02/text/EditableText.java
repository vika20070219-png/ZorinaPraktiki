package practice02.text;

import java.util.function.Consumer;

public abstract class EditableText implements CharSequence {
    private final StringBuilder text = new StringBuilder();

    public void append(String value) {
        edit(builder -> builder.append(value));
    }

    public void insert(int offset, String value) {
        edit(builder -> builder.insert(offset, value));
    }

    public void delete(int start, int end) {
        edit(builder -> builder.delete(start, end));
    }

    public void replace(int start, int end, String value) {
        edit(builder -> builder.replace(start, end, value));
    }

    public void setCharAt(int index, char value) {
        edit(builder -> builder.setCharAt(index, value));
    }

    public void setLength(int length) {
        edit(builder -> builder.setLength(length));
    }

    public void reverse() {
        edit(StringBuilder::reverse);
    }

    @Override
    public int length() {
        return text.length();
    }

    @Override
    public char charAt(int index) {
        return text.charAt(index);
    }

    @Override
    public CharSequence subSequence(int start, int end) {
        return text.subSequence(start, end);
    }

    @Override
    public String toString() {
        return text.toString();
    }

    protected final void restore(String previous) {
        text.replace(0, text.length(), previous);
    }

    protected abstract void afterEdit(String before, String after);

    private void edit(Consumer<StringBuilder> action) {
        String before = text.toString();
        action.accept(text);
        String after = text.toString();
        if (!before.equals(after)) {
            afterEdit(before, after);
        }
    }
}
