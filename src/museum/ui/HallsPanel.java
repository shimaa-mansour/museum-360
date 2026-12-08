package museum.ui;

import java.awt.BorderLayout;

public class HallsPanel extends BasePanel {

    public HallsPanel() {
        super("Gallery & Exhibition", "Owner: Shaimaa - 2D Array");
        content.add(todo("TODO: Create halls, show each hall as a grid of buttons, place / remove artifacts (no duplicate positions)"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
