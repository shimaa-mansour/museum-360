package museum.ui;

import java.awt.BorderLayout;

public class VisitorsPanel extends BasePanel {

    public VisitorsPanel() {
        super("Visitor Management", "Owner: Shaimaa - Circular Queue");
        content.add(todo("TODO: Register visitor / group, show waiting queue, Admit next visitor"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
