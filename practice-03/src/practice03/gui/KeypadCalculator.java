package practice03.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class KeypadCalculator {
    private final JTextField display = new JTextField(19);
    private final StringBuilder number = new StringBuilder();
    private BigDecimal total = BigDecimal.ZERO;
    private BigDecimal term = BigDecimal.ZERO;
    private char pending = '+';
    private boolean resolved;

    JComponent panel() {
        JPanel panel = Window.panel();
        JPanel header = new JPanel(new BorderLayout(6, 6));
        header.add(Window.title("Кнопочный калькулятор"), BorderLayout.NORTH);
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setText("0");
        header.add(display, BorderLayout.CENTER);
        JButton clear = new JButton("C");
        clear.addActionListener(event -> reset());
        header.add(clear, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);
        JPanel grid = new JPanel(new GridLayout(4, 4, 6, 6));
        for (char key : "789/456*123-0.=+".toCharArray()) {
            JButton button = new JButton(String.valueOf(key));
            button.addActionListener(event -> accept(key));
            grid.add(button);
        }
        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    private void reset() {
        number.setLength(0);
        total = BigDecimal.ZERO;
        term = BigDecimal.ZERO;
        pending = '+';
        resolved = false;
        display.setText("0");
    }

    private void accept(char key) {
        if (Character.isDigit(key) || key == '.') {
            if (resolved) {
                reset();
            }
            if (key == '.' && number.indexOf(".") >= 0) {
                return;
            }
            if (key == '.' && (number.isEmpty() || number.toString().equals("-"))) {
                number.append('0');
            }
            number.append(key);
            display.setText(number.toString());
            return;
        }
        if (number.isEmpty() && key == '-' && !resolved && pending == '+'
                && total.signum() == 0 && term.signum() == 0) {
            number.append(key);
            display.setText(number.toString());
            return;
        }
        if (number.isEmpty() || number.toString().equals("-")) {
            return;
        }
        try {
            BigDecimal next = new BigDecimal(number.toString());
            if (pending == '*' || pending == '/') {
                term = Arithmetic.apply(term, pending, next);
            } else {
                total = total.add(term);
                term = pending == '-' ? next.negate() : next;
            }
            number.setLength(0);
            if (key == '=') {
                BigDecimal result = total.add(term);
                reset();
                number.append(Arithmetic.display(result));
                display.setText(number.toString());
                resolved = true;
            } else {
                pending = key;
                resolved = false;
                display.setText(Arithmetic.display(total.add(term)) + " " + key);
            }
        } catch (ArithmeticException exception) {
            reset();
            display.setText("Деление на ноль");
        }
    }

    public static void main(String[] args) {
        Window.start("Кнопочный калькулятор", () -> new KeypadCalculator().panel());
    }
}
