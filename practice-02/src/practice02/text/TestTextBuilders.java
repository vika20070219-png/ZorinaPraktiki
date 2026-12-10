package practice02.text;

import java.util.function.BiConsumer;

public class TestTextBuilders {
    public static void main(String[] args) {
        UndoStringBuilder undo = new UndoStringBuilder();
        undo.append("Java");
        undo.insert(0, "Я изучаю ");
        undo.replace(2, 8, "читаю о");
        System.out.println("После правок: " + undo);
        while (undo.undo()) {
            System.out.println("После undo: [" + undo + "]");
        }
        System.out.println("Отмена без истории: " + undo.undo());

        ObservableStringBuilder observable = new ObservableStringBuilder();
        BiConsumer<String, String> printChange =
                (before, after) -> System.out.println("Изменение: [" + before + "] -> [" + after + "]");
        observable.addListener(printChange);
        observable.append("кот");
        observable.setCharAt(1, 'и');
        observable.append("");
        observable.removeListener(printChange);
        observable.reverse();
        System.out.println("После отписки: " + observable);
    }
}
