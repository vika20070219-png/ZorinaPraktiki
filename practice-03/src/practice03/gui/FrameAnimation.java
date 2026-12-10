package practice03.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

public class FrameAnimation {
    private static final int FRAME_COUNT = 6;
    private final List<BufferedImage> frames;
    private final JLabel state = new JLabel();
    private int index;
    private final JPanel canvas = new JPanel() {
        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            BufferedImage frame = frames.get(index);
            double scale = Math.min((double) getWidth() / frame.getWidth(),
                    (double) getHeight() / frame.getHeight());
            int width = (int) (scale * frame.getWidth());
            int height = (int) (scale * frame.getHeight());
            graphics.drawImage(frame, (getWidth() - width) / 2, (getHeight() - height) / 2, width, height, null);
        }
    };
    private final Timer timer = new Timer(250, event -> advance());

    FrameAnimation(List<BufferedImage> frames) {
        this.frames = List.copyOf(frames);
    }

    static List<BufferedImage> load(Path stripPath) throws IOException {
        BufferedImage strip = ImageViewer.load(stripPath);
        if (strip.getWidth() % FRAME_COUNT != 0) {
            throw new IOException("Ширина изображения должна делиться на " + FRAME_COUNT + ".");
        }
        int width = strip.getWidth() / FRAME_COUNT;
        List<BufferedImage> images = new ArrayList<>();
        for (int i = 0; i < FRAME_COUNT; i++) {
            images.add(strip.getSubimage(i * width, 0, width, strip.getHeight()));
        }
        return images;
    }

    private void advance() {
        index = (index + 1) % frames.size();
        update();
    }

    private void update() {
        state.setText("Кадр %d из %d%s".formatted(index + 1, frames.size(), timer.isRunning() ? "" : " | Пауза"));
        canvas.repaint();
    }

    JComponent panel() {
        JPanel panel = Window.panel();
        canvas.setPreferredSize(new Dimension(480, 250));
        JButton toggle = new JButton("Пауза");
        JButton step = new JButton("Следующий кадр");
        toggle.addActionListener(event -> {
            if (timer.isRunning()) {
                timer.stop();
                toggle.setText("Старт");
            } else {
                timer.start();
                toggle.setText("Пауза");
            }
            update();
        });
        step.addActionListener(event -> advance());
        JPanel controls = new JPanel();
        controls.add(state);
        controls.add(toggle);
        controls.add(step);
        panel.add(Window.title("Покадровая анимация"), BorderLayout.NORTH);
        panel.add(canvas, BorderLayout.CENTER);
        panel.add(controls, BorderLayout.SOUTH);
        timer.start();
        update();
        return panel;
    }

    public static void main(String[] args) {
        Path path = Path.of(args.length == 0 ? "assets/animation.png" : args[0]);
        try {
            List<BufferedImage> images = load(path);
            Window.start("Покадровая анимация", () -> new FrameAnimation(images).panel());
        } catch (IOException exception) {
            System.err.println("Не удалось загрузить кадры: " + exception.getMessage());
        }
    }
}
