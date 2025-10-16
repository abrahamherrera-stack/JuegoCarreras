package Vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Abraham
 */
public class CircularProgressBar extends JComponent {
    private int progress = 0; // valor entre 0 y 100
    private Color color = new Color(255, 0, 0);

    public CircularProgressBar() {
        setPreferredSize(new Dimension(120, 120));
    }

    public void setProgress(int progress) {
        this.progress = Math.min(100, Math.max(0, progress));
        repaint();
    }

    public int getProgress() {
        return progress;
    }

    public void setColor(Color color) {
        this.color = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int size = Math.min(getWidth(), getHeight());
        int x = (getWidth() - size) / 2;
        int y = (getHeight() - size) / 2;

        // Fondo gris
        g2.setColor(Color.DARK_GRAY);
        g2.fillOval(x, y, size, size);

        // Progreso
        g2.setColor(color);
        g2.fillArc(x, y, size, size, 90, - (int) (360 * (progress / 100.0)));

        // Círculo interior
        g2.setColor(getBackground());
        g2.fillOval(x + 15, y + 15, size - 30, size - 30);

        // Texto del porcentaje
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 20));
        String text = progress + "%";
        FontMetrics fm = g2.getFontMetrics();
        int tx = (getWidth() - fm.stringWidth(text)) / 2;
        int ty = (getHeight() + fm.getAscent()) / 2 - 5;
        g2.drawString(text, tx, ty);
    }
}