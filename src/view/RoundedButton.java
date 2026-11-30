package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

/**
 * Tombol dengan sudut membulat.
 *
 * @author LENOVO
 */
public class RoundedButton extends JButton {

    private Color warnaIsi = Color.WHITE;
    private Color warnaGaris = new Color(0xBDBDBD);
    private int radius = 14;
    private boolean hover;

    public RoundedButton() {
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setMargin(new Insets(0, 0, 0, 0));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hover = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hover = false;
                repaint();
            }
        });
    }

    public Color getWarnaIsi() {
        return warnaIsi;
    }

    public void setWarnaIsi(Color warnaIsi) {
        this.warnaIsi = warnaIsi;
        repaint();
    }

    public Color getWarnaGaris() {
        return warnaGaris;
    }

    public void setWarnaGaris(Color warnaGaris) {
        this.warnaGaris = warnaGaris;
        repaint();
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    private Color warnaHover() {
        return warnaIsi.equals(Color.WHITE) ? new Color(0xEAF3FB) : new Color(0x6FA5DC);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(hover ? warnaHover() : warnaIsi);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.setColor(warnaGaris);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();

        super.paintComponent(g);
    }
}
