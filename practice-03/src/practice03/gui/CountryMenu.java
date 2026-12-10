package practice03.gui;

import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class CountryMenu {
    private record Country(String name, String center, String description) {
        @Override
        public String toString() {
            return name;
        }
    }

    JComponent panel() {
        Country[] countries = {
            new Country("Australia", "Канберра", "Государство в Южном полушарии."),
            new Country("China", "Пекин", "Страна в Восточной Азии."),
            new Country("England", "Лондон", "Часть Соединённого Королевства."),
            new Country("Russia", "Москва", "Страна в Европе и Азии.")
        };
        JComboBox<Country> select = new JComboBox<>(countries);
        JLabel info = new JLabel();
        Runnable update = () -> {
            Country country = countries[select.getSelectedIndex()];
            info.setText("<html><b>" + country.center() + "</b><br>" + country.description() + "</html>");
        };
        select.addActionListener(event -> update.run());
        update.run();
        JPanel body = new JPanel(new BorderLayout(8, 12));
        body.add(select, BorderLayout.NORTH);
        body.add(info, BorderLayout.CENTER);
        JPanel panel = Window.panel();
        panel.add(Window.title("Сведения о стране"), BorderLayout.NORTH);
        panel.add(body, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        Window.start("Выбор страны", () -> new CountryMenu().panel());
    }
}
