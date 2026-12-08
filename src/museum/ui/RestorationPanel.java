package museum.ui;

import java.awt.BorderLayout;

public class RestorationPanel extends BasePanel {

    public RestorationPanel() {
        super("Restoration Management", "Owner: Shaimaa - Queue");
        content.add(todo("TODO: New request (artifact + reason), show pending queue, Process next, completed list"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
