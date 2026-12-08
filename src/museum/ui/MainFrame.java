package museum.ui;

import museum.service.MuseumData;
import museum.storage.FileStore;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/** Main window: sidebar on the left, one page per module on the right. Nobody needs to edit this file. */
public class MainFrame extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel center = new JPanel(cards);

    private final String[] names = {
        "Dashboard", "Artifacts", "Time Capsule", "Halls & Exhibitions",
        "Storage", "Visitors", "Restoration", "Activity History"
    };
    private final BasePanel[] pages = {
        new DashboardPanel(), new ArtifactsPanel(), new TimeCapsulePanel(), new HallsPanel(),
        new StoragePanel(), new VisitorsPanel(), new RestorationPanel(), new HistoryPanel()
    };
    private final JButton[] buttons = new JButton[names.length];

    public MainFrame() {
        super(Theme.APP_NAME + " - Smart Museum Management System");

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Theme.SIDEBAR);
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(24, 0, 24, 0));

        JLabel logo = new JLabel(Theme.APP_NAME);
        logo.setFont(Theme.TITLE.deriveFont(Font.BOLD, 22f));
        logo.setForeground(Theme.GOLD);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 20, 24, 20));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);

        for (int i = 0; i < names.length; i++) {
            center.add(pages[i], names[i]);
            JButton b = Theme.sidebarButton(names[i]);
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            final int index = i;
            b.addActionListener(e -> showPage(index));
            buttons[i] = b;
            sidebar.add(b);
        }
        sidebar.add(Box.createVerticalGlue());

        add(sidebar, BorderLayout.WEST);
        add(center, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                    FileStore.save(MuseumData.get());
                } catch (RuntimeException ex) {
                    System.out.println("Could not save: " + ex.getMessage());
                }
                dispose();
                System.exit(0);
            }
        });

        setSize(1200, 750);
        setLocationRelativeTo(null);
        showPage(0);
    }

    private void showPage(int index) {
        try {
            pages[index].refresh();
        } catch (UnsupportedOperationException ex) {
            System.out.println("Not implemented yet: " + ex.getMessage());
        }
        cards.show(center, names[index]);
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setForeground(i == index ? Theme.GOLD : Theme.BEIGE);
        }
    }
}
