package museum.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.JTableHeader;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

/** Colors, fonts and styled components. Use these everywhere so all pages look the same. */
public final class Theme {

    public static final String APP_NAME = "MUSEUM 360";

    public static final Color BG = new Color(0x15, 0x11, 0x0D);         // near black
    public static final Color SIDEBAR = new Color(0x2B, 0x1E, 0x14);    // dark brown
    public static final Color CARD = new Color(0x22, 0x19, 0x12);
    public static final Color GOLD = new Color(0xC9, 0xA2, 0x27);
    public static final Color BEIGE = new Color(0xE8, 0xDC, 0xC0);
    public static final Color BEIGE_DIM = new Color(0xA8, 0x9C, 0x84);
    public static final Color DANGER = new Color(0xC0, 0x4B, 0x3A);

    public static final Font TITLE = new Font("SansSerif", Font.BOLD, 24);
    public static final Font BODY = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font SMALL = new Font("SansSerif", Font.PLAIN, 12);

    private Theme() {
    }

    public static JButton button(String text) {
        JButton b = new JButton(text);
        b.setFont(BODY);
        b.setBackground(GOLD);
        b.setForeground(BG);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton sidebarButton(String text) {
        JButton b = new JButton(text);
        b.setFont(BODY);
        b.setBackground(SIDEBAR);
        b.setForeground(BEIGE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setHorizontalAlignment(JButton.LEFT);
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static void styleTable(JTable table) {
        table.setFont(BODY);
        table.setRowHeight(28);
        table.setBackground(CARD);
        table.setForeground(BEIGE);
        table.setGridColor(SIDEBAR);
        table.setSelectionBackground(GOLD);
        table.setSelectionForeground(BG);
        JTableHeader h = table.getTableHeader();
        h.setFont(BODY.deriveFont(Font.BOLD));
        h.setBackground(SIDEBAR);
        h.setForeground(GOLD);
    }
}
