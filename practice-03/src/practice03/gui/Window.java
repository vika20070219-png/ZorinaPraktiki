package practice03.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

final class Window {
    private Window() {}

    static void show(String title, JComponent content) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(content);
        if (content instanceof TextEditor editor) {
            frame.setJMenuBar(editor.menu());
        }
        frame.pack();
        frame.setMinimumSize(frame.getSize());
        frame.setLocationByPlatform(true);
        frame.setVisible(true);
    }

    static void start(String title, java.util.function.Supplier<? extends JComponent> content) {
        SwingUtilities.invokeLater(() -> show(title, content.get()));
    }

    static JLabel title(String text) {
        JLabel title = new JLabel(text);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 19f));
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        return title;
    }

    static javax.swing.JPanel panel() {
        var panel = new javax.swing.JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        return panel;
    }
}
