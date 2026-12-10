package practice03.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Scoreboard {
    private final String[] teams = {"AC Milan", "Real Madrid"};
    private final int[] goals = new int[2];
    private final JLabel score = new JLabel();
    private final JLabel scorer = new JLabel("Last Scorer: N/A");
    private final JLabel winner = new JLabel();

    JComponent panel() {
        JPanel panel = Window.panel();
        panel.add(Window.title("Табло матча"), BorderLayout.NORTH);
        JPanel labels = new JPanel(new GridLayout(3, 1, 0, 6));
        labels.add(score);
        labels.add(scorer);
        labels.add(winner);
        panel.add(labels, BorderLayout.CENTER);
        JPanel controls = new JPanel(new GridLayout(1, 2, 8, 0));
        for (int i = 0; i < teams.length; i++) {
            int team = i;
            JButton button = new JButton(teams[i]);
            button.addActionListener(event -> {
                goals[team]++;
                scorer.setText("Last Scorer: " + teams[team]);
                updateScore();
            });
            controls.add(button);
        }
        panel.add(controls, BorderLayout.SOUTH);
        updateScore();
        return panel;
    }

    private void updateScore() {
        score.setText("Result: %d X %d".formatted(goals[0], goals[1]));
        String lead = goals[0] == goals[1] ? "DRAW" : teams[goals[0] > goals[1] ? 0 : 1];
        winner.setText("Winner: " + lead);
    }

    public static void main(String[] args) {
        Window.start("AC Milan - Real Madrid", () -> new Scoreboard().panel());
    }
}
