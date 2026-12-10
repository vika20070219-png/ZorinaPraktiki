package practice03.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Supplier;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

@SuppressWarnings("serial")
public class TextEditor extends JPanel {
    private final JTextArea text = new JTextArea(8, 34);
    private final JLabel status = new JLabel("Готово");
    private final JMenuBar menu = new JMenuBar();
    private final Clipboard clipboard;
    private final Supplier<Path> destination;
    private final Runnable exit;

    TextEditor(Clipboard clipboard, Supplier<Path> destination, Runnable exit) {
        super(new BorderLayout());
        this.clipboard = clipboard;
        this.destination = destination == null ? this::chooseFile : destination;
        this.exit = exit == null ? this::close : exit;
        JMenu file = new JMenu("Файл");
        addItem(file, "Сохранить", this::save);
        addItem(file, "Выйти", this.exit);
        JMenu edit = new JMenu("Правка");
        addItem(edit, "Копировать", () -> copy(false));
        addItem(edit, "Вырезать", () -> copy(true));
        addItem(edit, "Вставить", this::paste);
        JMenu help = new JMenu("Справка");
        addItem(help, "О программе", () -> status.setText("Текстовый редактор. Сохранение в UTF-8."));
        menu.add(file);
        menu.add(edit);
        menu.add(help);

        JPanel panel = Window.panel();
        panel.add(Window.title("Текстовый редактор"), BorderLayout.NORTH);
        JPanel body = new JPanel(new BorderLayout(8, 8));
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
        JButton first = new JButton("Копировать");
        first.addActionListener(event -> copy(false));
        JButton second = new JButton("Вставить");
        second.addActionListener(event -> paste());
        buttons.add(first);
        buttons.add(second);
        body.add(buttons, BorderLayout.NORTH);
        body.add(new JScrollPane(text), BorderLayout.CENTER);
        panel.add(body, BorderLayout.CENTER);
        panel.add(status, BorderLayout.SOUTH);
        add(panel);
    }

    JMenuBar menu() {
        return menu;
    }

    private void addItem(JMenu parent, String title, Runnable action) {
        JMenuItem item = new JMenuItem(title);
        item.addActionListener(event -> action.run());
        parent.add(item);
    }

    private void copy(boolean cut) {
        String selection = text.getSelectedText();
        if (selection == null) {
            status.setText("Выделите текст.");
            return;
        }
        try {
            clipboard.setContents(new StringSelection(selection), null);
            if (cut) {
                text.replaceSelection("");
            }
            status.setText(cut ? "Вырезано" : "Скопировано");
        } catch (IllegalStateException exception) {
            status.setText("Буфер обмена занят.");
        }
    }

    private void paste() {
        try {
            if (clipboard.isDataFlavorAvailable(DataFlavor.stringFlavor)) {
                text.replaceSelection((String) clipboard.getData(DataFlavor.stringFlavor));
                status.setText("Вставлено");
            } else {
                status.setText("В буфере обмена нет текста.");
            }
        } catch (IOException | UnsupportedFlavorException | IllegalStateException exception) {
            status.setText("Текст из буфера обмена недоступен.");
        }
    }

    private Path chooseFile() {
        JFileChooser chooser = new JFileChooser();
        return chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile().toPath() : null;
    }

    private void save() {
        Path path = destination.get();
        if (path == null) {
            return;
        }
        try {
            Files.writeString(path, text.getText());
            status.setText("Сохранено: " + path.getFileName());
        } catch (IOException exception) {
            status.setText("Не удалось сохранить файл.");
        }
    }

    private void close() {
        java.awt.Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.dispose();
        }
    }

    public static void main(String[] args) {
        Window.start("Текстовый редактор",
                () -> new TextEditor(Toolkit.getDefaultToolkit().getSystemClipboard(), null, null));
    }
}
