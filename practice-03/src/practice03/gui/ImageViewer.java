package practice03.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ImageViewer {
    static BufferedImage load(Path path) throws IOException {
        BufferedImage image = ImageIO.read(path.toFile());
        if (image == null) {
            throw new IOException("Файл не является поддерживаемым изображением.");
        }
        return image;
    }

    static JComponent panel(BufferedImage image, String fileName) {
        JPanel panel = Window.panel();
        JPanel canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                double scale = Math.min((double) getWidth() / image.getWidth(),
                        (double) getHeight() / image.getHeight());
                int width = (int) Math.round(scale * image.getWidth());
                int height = (int) Math.round(scale * image.getHeight());
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g.drawImage(image, (getWidth() - width) / 2, (getHeight() - height) / 2, width, height, null);
                g.dispose();
            }
        };
        canvas.setPreferredSize(new Dimension(560, 300));
        panel.add(Window.title("Просмотр изображения"), BorderLayout.NORTH);
        panel.add(canvas, BorderLayout.CENTER);
        panel.add(new JLabel("%s (%d × %d)".formatted(fileName, image.getWidth(), image.getHeight())),
                BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Укажите путь: java ... practice03.gui.ImageViewer assets/sample.png");
            return;
        }
        try {
            Path path = Path.of(args[0]);
            BufferedImage image = load(path);
            Window.start("Просмотр изображения", () -> panel(image, path.getFileName().toString()));
        } catch (IOException | InvalidPathException exception) {
            System.err.println("Не удалось открыть изображение: " + exception.getMessage());
        }
    }
}
