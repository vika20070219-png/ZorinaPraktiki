package practice03.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class RandomShapes {
    private static final int WIDTH = 560;
    private static final int HEIGHT = 300;
    private static final int COUNT = 20;
    private final Random random;
    private final List<Shape> figures = new ArrayList<>();

    RandomShapes(Random random) {
        this.random = random;
    }

    private abstract static class Shape {
        final Color color;
        final int x;
        final int y;
        final int size;

        Shape(Color color, int x, int y, int size) {
            this.color = color;
            this.x = x;
            this.y = y;
            this.size = size;
        }

        abstract void draw(Graphics2D graphics);
    }

    private static final class Circle extends Shape {
        Circle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics2D graphics) {
            graphics.fillOval(x, y, size, size);
        }
    }

    private static final class Rectangle extends Shape {
        Rectangle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics2D graphics) {
            graphics.fillRect(x, y, size, size * 3 / 4);
        }
    }

    private static final class Triangle extends Shape {
        Triangle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics2D graphics) {
            graphics.fillPolygon(new int[]{x, x + size / 2, x + size},
                    new int[]{y + size, y, y + size}, 3);
        }
    }

    private void regenerate() {
        figures.clear();
        for (int i = 0; i < COUNT; i++) {
            int size = random.nextInt(20, 67);
            int x = random.nextInt(1, WIDTH - size);
            int y = random.nextInt(1, HEIGHT - size);
            Color color = Color.getHSBColor(random.nextFloat(), 0.63f, 0.78f);
            Shape shape = switch (random.nextInt(3)) {
                case 0 -> new Circle(color, x, y, size);
                case 1 -> new Rectangle(color, x, y, size);
                default -> new Triangle(color, x, y, size);
            };
            figures.add(shape);
        }
    }

    int count() {
        return figures.size();
    }

    JComponent panel() {
        JPanel panel = Window.panel();
        regenerate();
        JPanel canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.scale((double) getWidth() / RandomShapes.WIDTH, (double) getHeight() / RandomShapes.HEIGHT);
                for (Shape figure : figures) {
                    g.setColor(figure.color);
                    figure.draw(g);
                }
                g.dispose();
            }
        };
        canvas.setBackground(Color.WHITE);
        canvas.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        JButton again = new JButton("Новые фигуры");
        again.addActionListener(event -> {
            regenerate();
            canvas.repaint();
        });
        JPanel footer = new JPanel(new BorderLayout());
        footer.add(new JLabel("Фигур: " + COUNT), BorderLayout.WEST);
        footer.add(again, BorderLayout.EAST);
        panel.add(Window.title("Случайные фигуры"), BorderLayout.NORTH);
        panel.add(canvas, BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        Window.start("Случайные фигуры", () -> new RandomShapes(new Random()).panel());
    }
}
