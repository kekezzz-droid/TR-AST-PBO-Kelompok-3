package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Panel bersudut membulat dengan judul kecil di sudut kiri atas.
 *
 * @author LENOVO
 */
public class SectionPanel extends RoundedPanel {

    private String judul = "Section";

    public SectionPanel() {
        setLayout(null);
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        FontMetrics fm = g2.getFontMetrics();

        int lebar = fm.stringWidth(judul) + 22;
        int tinggi = fm.getHeight() + 6;
        int x = 12;
        int y = 4;

        g2.setColor(getBackground());
        g2.fillRoundRect(x, y, lebar, tinggi, 12, 12);
        g2.setColor(new Color(0xBDBDBD));
        g2.drawRoundRect(x, y, lebar, tinggi, 12, 12);
        g2.setColor(new Color(0x333333));
        g2.drawString(judul, x + 11, y + fm.getAscent() + 3);
        g2.dispose();
    }
}
