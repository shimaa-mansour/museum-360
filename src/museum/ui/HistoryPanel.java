package museum.ui;

import java.awt.BorderLayout;

public class HistoryPanel extends BasePanel {

    public HistoryPanel() {
        super("Activity History", "Owner: Menna - Stack (Undo) + SinglyLinkedList (log)");
        content.add(todo("TODO: Table of past activities + Undo button"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
