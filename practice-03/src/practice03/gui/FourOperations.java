package practice03.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FourOperations {
    JComponent panel() {
        JPanel panel = Window.panel();
        JTextField first = new JTextField(12);
        JTextField second = new JTextField(12);
        JLabel result = new JLabel("Результат: ");
        JPanel fields = new JPanel(new GridLayout(2, 2, 8, 8));
        fields.add(new JLabel("Первое число"));
        fields.add(first);
        fields.add(new JLabel("Второе число"));
        fields.add(second);
        JPanel body = new JPanel(new BorderLayout(8, 8));
        body.add(fields, BorderLayout.NORTH);
        JPanel operations = new JPanel(new GridLayout(1, 4, 6, 0));
        for (char operator : new char[]{'+', '-', '*', '/'}) {
            JButton button = new JButton(String.valueOf(operator));
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent event) {
                    try {
                        BigDecimal left = new BigDecimal(first.getText().strip().replace(',', '.'));
                        BigDecimal right = new BigDecimal(second.getText().strip().replace(',', '.'));
                        result.setText("Результат: " + Arithmetic.display(Arithmetic.apply(left, operator, right)));
                    } catch (NumberFormatException exception) {
                        result.setText("Введите два числа.");
                    } catch (ArithmeticException exception) {
                        result.setText("Деление на ноль.");
                    }
                }
            });
            operations.add(button);
        }
        body.add(operations, BorderLayout.CENTER);
        body.add(result, BorderLayout.SOUTH);
        panel.add(Window.title("Калькулятор двух чисел"), BorderLayout.NORTH);
        panel.add(body, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        Window.start("Четыре операции", () -> new FourOperations().panel());
    }
}
