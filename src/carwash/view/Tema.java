package carwash.view;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.UIResource;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.font.TextAttribute;
import java.awt.geom.Area;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.util.Collections;

/**
 * Tema tampilan (warna, font, gaya komponen) untuk seluruh View.
 * Kelas ini HANYA mengatur tampilan; tidak menyentuh controller, service, DAO, maupun alur program.
 *
 * Cara pakai:
 *  - Tema.pasang()  : sekali di main() sebelum jendela dibuat.
 *  - Tema.hias(this): di akhir konstruktor tiap jendela (menelusuri semua komponen dan memberi gaya).
 */
public final class Tema {

    // ===== Palet warna =====
    public static final Color NAVY        = new Color(0x0B2545);
    public static final Color PRIMER      = new Color(0x0284C7);
    public static final Color PRIMER_GLP  = new Color(0x0369A1);   // lebih gelap (tekan)
    public static final Color PRIMER_TRG  = new Color(0x38BDF8);   // lebih terang (hover/fokus)
    public static final Color LATAR       = new Color(0xEEF4F9);
    public static final Color KARTU       = Color.WHITE;
    public static final Color GARIS       = new Color(0xC9D8E6);
    public static final Color ZEBRA       = new Color(0xF5F9FC);
    public static final Color PILIH       = new Color(0xD3EAF9);
    public static final Color NONAKTIF    = new Color(0xE9EEF3);
    public static final Color TEKS        = new Color(0x1E293B);
    public static final Color TEKS_REDUP  = new Color(0x64748B);
    public static final Color SUKSES      = new Color(0x15803D);
    public static final Color SUKSES_BTN  = new Color(0x16A34A);
    public static final Color BAHAYA      = new Color(0xDC2626);
    public static final Color PERINGATAN  = new Color(0xD97706);
    public static final Color KERTAS      = new Color(0xFFFEF8);   // latar nota/struk

    // ===== Font =====
    private static final String FAMILI = pilihFamili();
    public static final Font FONT        = new Font(FAMILI, Font.PLAIN, 13);
    public static final Font FONT_TEBAL  = new Font(FAMILI, Font.BOLD, 13);
    public static final Font FONT_KECIL  = new Font(FAMILI, Font.BOLD, 12);

    private Tema() { }

    private static String pilihFamili() {
        String[] pilihan = {"Segoe UI", "SF Pro Text", "Helvetica Neue", "Inter", "Roboto", "Open Sans"};
        java.util.Set<String> ada = new java.util.HashSet<>(java.util.Arrays.asList(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
        for (String f : pilihan) if (ada.contains(f)) return f;
        return Font.SANS_SERIF;
    }

    // =====================================================================
    //  Pemasangan global (Look & Feel + default UIManager)
    // =====================================================================
    public static void pasang() {
        // kunci Nimbus harus diset SEBELUM setLookAndFeel
        UIManager.put("nimbusBase", PRIMER_GLP);
        UIManager.put("nimbusBlueGrey", new Color(0x8DA6BE));
        UIManager.put("nimbusFocus", PRIMER_TRG);
        UIManager.put("nimbusSelectionBackground", PRIMER);
        UIManager.put("nimbusLightBackground", KARTU);
        UIManager.put("control", LATAR);
        UIManager.put("text", TEKS);
        UIManager.put("defaultFont", FONT);

        boolean ok = false;
        try {
            for (UIManager.LookAndFeelInfo i : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(i.getName())) {
                    UIManager.setLookAndFeel(i.getClassName());
                    ok = true;
                    break;
                }
            }
            if (!ok) UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }

        // semua JButton (termasuk tombol di JOptionPane) memakai gaya tema
        UIManager.put("ButtonUI", TombolUI.class.getName());

        UIManager.put("OptionPane.background", LATAR);
        UIManager.put("OptionPane.messageForeground", TEKS);
        UIManager.put("OptionPane.messageFont", FONT);
        UIManager.put("OptionPane.buttonFont", FONT_TEBAL);
        UIManager.put("OptionPane.buttonPadding", 8);
        UIManager.put("ScrollBar.thumbHeight", 10);
    }

    // =====================================================================
    //  Penelusur: beri gaya ke semua komponen sebuah jendela
    // =====================================================================
    public static void hias(Window w) {
        if (w instanceof RootPaneContainer) {
            ((RootPaneContainer) w).getContentPane().setBackground(LATAR);
        }
        telusuri(w);
    }

    private static void telusuri(Component c) {
        if (c instanceof JSpinner)    { spinner((JSpinner) c); return; }
        if (c instanceof JComboBox)   { combo((JComboBox<?>) c); return; }
        if (c instanceof JTable)      { tabel((JTable) c); return; }
        if (c instanceof JTextField)  { isian((JTextField) c); return; }
        if (c instanceof JTextArea)   { area((JTextArea) c); return; }
        if (c instanceof JScrollPane) {
            JScrollPane sp = (JScrollPane) c;
            sp.setBorder(new BorderBulat(GARIS, 0, false));
            sp.getViewport().setBackground(KARTU);
            sp.getVerticalScrollBar().setUnitIncrement(16);
            Component v = sp.getViewport().getView();
            if (v != null) telusuri(v);
            return;
        }
        if (c instanceof JLabel) {
            JLabel l = (JLabel) c;
            Font f = l.getFont();
            boolean besar = f != null && f.isBold() && f.getSize() >= 16;
            l.setFont(samakan(f == null || f instanceof UIResource ? FONT : f));
            l.setForeground(besar ? NAVY : TEKS);
            return;
        }
        if (c instanceof JButton) {
            JButton b = (JButton) c;
            Font f = b.getFont();
            int ukuran = (f == null || f instanceof UIResource) ? 13 : f.getSize();
            b.setFont(new Font(FAMILI, Font.BOLD, ukuran));
            return;
        }
        if (c instanceof JTabbedPane) {
            JTabbedPane tp = (JTabbedPane) c;
            tp.setFont(FONT_TEBAL);
            tp.setForeground(TEKS);
            tp.setBackground(new Color(0xDCE8F2));
            tp.setOpaque(true);
        }
        if (c instanceof JPanel) {
            JPanel p = (JPanel) c;
            p.setBackground(LATAR);
            hiasBorder(p.getBorder());
        }
        if (c instanceof Container) {
            for (Component k : ((Container) c).getComponents()) telusuri(k);
        }
    }

    /** Ubah TitledBorder (juga yang dibungkus CompoundBorder) menjadi bergaya, tanpa mengubah ukurannya. */
    private static void hiasBorder(Border b) {
        if (b instanceof TitledBorder) {
            TitledBorder t = (TitledBorder) b;
            t.setTitleFont(FONT_KECIL);
            t.setTitleColor(PRIMER_GLP);
            t.setBorder(new BorderBulat(GARIS, 0, true));
        } else if (b instanceof CompoundBorder) {
            hiasBorder(((CompoundBorder) b).getOutsideBorder());
            hiasBorder(((CompoundBorder) b).getInsideBorder());
        }
    }

    private static Font samakan(Font f) {
        if (f == null) return FONT;
        String fam = f.getFamily();
        if (Font.MONOSPACED.equalsIgnoreCase(fam) || "Monospaced".equalsIgnoreCase(fam)) return f;
        return new Font(FAMILI, f.getStyle(), f.getSize());
    }

    // =====================================================================
    //  Gaya per jenis komponen
    // =====================================================================
    private static void isian(JTextField f) {
        f.setFont(FONT);
        f.setForeground(TEKS);
        f.setBackground(KARTU);
        f.setCaretColor(PRIMER_GLP);
        f.setSelectionColor(PILIH);
        f.setSelectedTextColor(NAVY);
        f.setDisabledTextColor(TEKS_REDUP);
        final BorderBulat bd = new BorderBulat(GARIS, 6, false);
        f.setBorder(bd);
        f.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) { bd.warna = PRIMER; f.repaint(); }
            @Override public void focusLost(FocusEvent e)   { bd.warna = GARIS;  f.repaint(); }
        });
        f.addPropertyChangeListener("enabled", e -> f.setBackground(f.isEnabled() ? KARTU : NONAKTIF));
        f.setBackground(f.isEnabled() ? KARTU : NONAKTIF);
    }

    private static void area(JTextArea a) {
        a.setBackground(KERTAS);
        a.setForeground(new Color(0x111827));
        a.setSelectionColor(PILIH);
        a.setSelectedTextColor(NAVY);
    }

    private static void combo(JComboBox<?> cb) {
        cb.setFont(FONT);
        cb.setBackground(KARTU);
        cb.setForeground(TEKS);
        cb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        @SuppressWarnings({"unchecked", "rawtypes"})
        JComboBox raw = cb;
        raw.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                                    boolean sel, boolean focus) {
                super.getListCellRendererComponent(list, value, index, sel, focus);
                setFont(FONT);
                setBorder(new EmptyBorder(5, 8, 5, 8));
                setForeground(sel && index >= 0 ? NAVY : TEKS);
                setBackground(sel && index >= 0 ? PILIH : KARTU);
                return this;
            }
        });
    }

    private static void spinner(JSpinner sp) {
        sp.setFont(FONT);
        JComponent ed = sp.getEditor();
        if (ed instanceof JSpinner.DefaultEditor) {
            JFormattedTextField tf = ((JSpinner.DefaultEditor) ed).getTextField();
            tf.setFont(FONT);
            tf.setForeground(TEKS);
            tf.setBackground(KARTU);
            tf.setSelectionColor(PILIH);
            tf.setSelectedTextColor(NAVY);
        }
    }

    private static void tabel(JTable t) {
        t.setFont(FONT);
        t.setForeground(TEKS);
        t.setBackground(KARTU);
        t.setRowHeight(30);
        t.setShowGrid(false);
        t.setShowHorizontalLines(true);
        t.setGridColor(new Color(0xE3ECF4));
        t.setIntercellSpacing(new Dimension(0, 1));
        t.setFillsViewportHeight(true);
        t.setSelectionBackground(PILIH);
        t.setSelectionForeground(NAVY);
        t.setDefaultRenderer(Object.class, new SelRenderer());

        JTableHeader h = t.getTableHeader();
        if (h != null) {
            h.setDefaultRenderer(new HeaderRenderer());
            h.setBackground(NAVY);
            h.setForeground(Color.WHITE);
            h.setFont(FONT_KECIL);
        }
    }

    /** Judul besar berjarak huruf agak renggang (kesan elegan). */
    public static void renggang(JLabel l) {
        l.setFont(l.getFont().deriveFont(Collections.singletonMap(TextAttribute.TRACKING, 0.08f)));
    }

    // =====================================================================
    //  Renderer tabel
    // =====================================================================
    private static final class SelRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean sel,
                                                       boolean focus, int row, int col) {
            super.getTableCellRendererComponent(table, value, sel, false, row, col);
            setOpaque(true);
            setFont(FONT);
            setBorder(new EmptyBorder(0, 12, 0, 12));
            setForeground(sel ? NAVY : TEKS);
            setBackground(sel ? PILIH : (row % 2 == 0 ? KARTU : ZEBRA));
            // kolom "Status" diberi warna penanda
            if ("Status".equals(table.getColumnName(col)) && value != null) {
                String s = String.valueOf(value);
                setFont(FONT_TEBAL);
                setForeground("BATAL".equalsIgnoreCase(s) ? BAHAYA : SUKSES);
            }
            return this;
        }
    }

    private static final class HeaderRenderer extends DefaultTableCellRenderer {
        HeaderRenderer() { setHorizontalAlignment(LEFT); }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean sel,
                                                       boolean focus, int row, int col) {
            super.getTableCellRendererComponent(table, value, false, false, row, col);
            setOpaque(true);
            setBackground(NAVY);
            setForeground(Color.WHITE);
            setFont(FONT_KECIL);
            setBorder(new CompoundBorder(new MatteBorder(0, 0, 3, 0, PRIMER_TRG),
                    new EmptyBorder(8, 12, 7, 12)));
            return this;
        }
    }

    // =====================================================================
    //  Border sudut membulat
    // =====================================================================
    public static final class BorderBulat extends AbstractBorder {
        Color warna;
        private final int pad;
        private final boolean sudutDariSendiri;

        /**
         * @param pad               ruang dalam tambahan di luar garis 1px
         * @param sudutDariSendiri  true: warna di luar lengkung = warna komponen itu sendiri;
         *                          false: = warna induknya
         */
        BorderBulat(Color warna, int pad, boolean sudutDariSendiri) {
            this.warna = warna;
            this.pad = pad;
            this.sudutDariSendiri = sudutDariSendiri;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int arc = 12;
            if (pad > 0 || sudutDariSendiri) {
                Color luar = sudutDariSendiri || c.getParent() == null ? c.getBackground() : c.getParent().getBackground();
                Area sudut = new Area(new Rectangle2D.Float(x, y, w, h));
                sudut.subtract(new Area(new RoundRectangle2D.Float(x, y, w, h, arc, arc)));
                g2.setColor(luar);
                g2.fill(sudut);
            }
            if (pad > 0 || sudutDariSendiri) {
                g2.setColor(warna);
                g2.setStroke(new BasicStroke(1.2f));
                g2.draw(new RoundRectangle2D.Float(x + 0.6f, y + 0.6f, w - 1.2f, h - 1.2f, arc, arc));
            } else {
                g2.setColor(warna);
                g2.drawRect(x, y, w - 1, h - 1);
            }
            g2.dispose();
        }

        @Override public Insets getBorderInsets(Component c) {
            int i = 1 + pad;
            if (sudutDariSendiri) return new Insets(i + 1, i + 7, i + 3, i + 7);   // kotak berjudul
            return new Insets(i, i + (pad > 0 ? 4 : 0), i, i + (pad > 0 ? 4 : 0));
        }
        @Override public Insets getBorderInsets(Component c, Insets in) {
            Insets s = getBorderInsets(c);
            in.set(s.top, s.left, s.bottom, s.right);
            return in;
        }
    }

    // =====================================================================
    //  Tombol bergaya (dipakai semua JButton lewat UIManager "ButtonUI")
    // =====================================================================
    public static class TombolUI extends BasicButtonUI {
        private static final int P_PRIMER = 0, P_SUKSES = 1, P_BAHAYA = 2, P_UBAH = 3, P_NETRAL = 4;

        public static ComponentUI createUI(JComponent c) { return new TombolUI(); }

        /** Jenis warna ditentukan dari teks tombol agar kode View tidak perlu diubah. */
        private static int jenis(String teks) {
            if (teks == null) return P_PRIMER;
            String s = teks.trim().toLowerCase();
            if (s.startsWith("hapus") || s.startsWith("batalkan") || s.equals("keluar")) return P_BAHAYA;
            if (s.startsWith("simpan")) return P_SUKSES;
            if (s.equals("ubah")) return P_UBAH;
            if (s.equals("bersihkan") || s.equals("reset") || s.equals("tutup") || s.startsWith("tampilkan semua")
                    || s.startsWith("muat ulang") || s.equals("no") || s.equals("tidak") || s.equals("batal")
                    || s.equals("cancel")) return P_NETRAL;
            return P_PRIMER;
        }

        private static Color dasar(int j) {
            switch (j) {
                case P_SUKSES: return SUKSES_BTN;
                case P_BAHAYA: return BAHAYA;
                case P_UBAH:   return PERINGATAN;
                case P_NETRAL: return KARTU;
                default:       return PRIMER;
            }
        }

        @Override
        protected void installDefaults(AbstractButton b) {
            b.setOpaque(false);
            b.setContentAreaFilled(false);
            b.setFocusPainted(false);
            b.setRolloverEnabled(true);
            b.setBorder(new EmptyBorder(8, 18, 8, 18));
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            if (b.getFont() == null || b.getFont() instanceof UIResource) {
                b.setFont(new Font(FAMILI, Font.BOLD, 13));
            }
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            ButtonModel m = b.getModel();
            int j = jenis(b.getText());
            Color base = dasar(j);
            Color isi;
            if (!b.isEnabled())       isi = NONAKTIF;
            else if (m.isPressed())   isi = j == P_NETRAL ? new Color(0xDCE7F1) : gelap(base, 0.80f);
            else if (m.isRollover())  isi = j == P_NETRAL ? new Color(0xF2F8FD) : terang(base, 0.14f);
            else                      isi = base;

            int w = c.getWidth(), h = c.getHeight();
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            RoundRectangle2D.Float bentuk = new RoundRectangle2D.Float(0.5f, 0.5f, w - 1.5f, h - 2.5f, 12, 12);

            // bayangan halus
            if (b.isEnabled() && !m.isPressed()) {
                g2.setColor(new Color(11, 37, 69, 28));
                g2.fill(new RoundRectangle2D.Float(0.5f, 2f, w - 1.5f, h - 2.5f, 12, 12));
            }
            if (j == P_NETRAL || !b.isEnabled()) {
                g2.setColor(isi);
            } else {
                g2.setPaint(new GradientPaint(0, 0, terang(isi, 0.10f), 0, h, isi));
            }
            g2.fill(bentuk);
            if (j == P_NETRAL || !b.isEnabled()) {
                g2.setColor(m.isRollover() && b.isEnabled() ? PRIMER : GARIS);
                g2.setStroke(new BasicStroke(1.2f));
                g2.draw(bentuk);
            }
            if (b.hasFocus() && b.isEnabled()) {
                g2.setColor(new Color(56, 189, 248, 170));
                g2.setStroke(new BasicStroke(1.6f));
                g2.draw(new RoundRectangle2D.Float(2.5f, 2.5f, w - 5.5f, h - 7f, 9, 9));
            }
            g2.dispose();
            super.paint(g, c);
        }

        @Override
        protected void paintText(Graphics g, JComponent c, Rectangle r, String teks) {
            AbstractButton b = (AbstractButton) c;
            FontMetrics fm = b.getFontMetrics(b.getFont());
            int j = jenis(b.getText());
            Color warnaTeks;
            if (!b.isEnabled())       warnaTeks = TEKS_REDUP;
            else if (j == P_NETRAL)   warnaTeks = TEKS;
            else                      warnaTeks = Color.WHITE;
            g.setColor(warnaTeks);
            javax.swing.plaf.basic.BasicGraphicsUtils.drawStringUnderlineCharAt(g, teks,
                    b.getDisplayedMnemonicIndex(), r.x, r.y + fm.getAscent());
        }

        private static Color terang(Color c, float f) {
            return new Color(Math.min(255, Math.round(c.getRed() + (255 - c.getRed()) * f)),
                    Math.min(255, Math.round(c.getGreen() + (255 - c.getGreen()) * f)),
                    Math.min(255, Math.round(c.getBlue() + (255 - c.getBlue()) * f)));
        }

        private static Color gelap(Color c, float f) {
            return new Color(Math.round(c.getRed() * f), Math.round(c.getGreen() * f), Math.round(c.getBlue() * f));
        }
    }
}
