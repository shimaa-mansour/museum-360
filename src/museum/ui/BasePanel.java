package museum.ui;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/** Every page extends this: it gives the title header and an empty "content" area. */
public abstract class BasePanel extends JPanel {

    protected final JPanel content = new JPanel(new BorderLayout(10, 10));

    protected BasePanel(String title, String subtitle) {
        setLayout(new BorderLayout());
        setBackground(Theme.BG);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        JLabel t = new JLabel(title);
        t.setFont(Theme.TITLE);
        t.setForeground(Theme.GOLD);
        JLabel s = new JLabel(subtitle);
        s.setFont(Theme.SMALL);
        s.setForeground(Theme.BEIGE_DIM);
        header.add(t);
        header.add(s);

        content.setOpaque(false);
        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
    }

    /** Called every time this page is opened from the sidebar. Reload tables and labels here. */
    public void refresh() {
    }

    /** Temporary placeholder text. Delete it when you build the page. */
    protected static JLabel todo(String text) {
        JLabel l = new JLabel("<html><div style='text-align:center'>" + text + "</div></html>", SwingConstants.CENTER);
        l.setFont(Theme.BODY);
        l.setForeground(Theme.BEIGE_DIM);
        return l;
    }
}
