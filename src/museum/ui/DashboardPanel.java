package museum.ui;

import java.awt.BorderLayout;

public class DashboardPanel extends BasePanel {

    public DashboardPanel() {
        super("Dashboard", "Together (last step)");
        content.add(todo("TODO: Number cards: artifacts, halls used/free, visitors waiting, pending restorations, storage used/free + latest activities"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
