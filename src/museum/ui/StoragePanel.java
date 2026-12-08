package museum.ui;

import java.awt.BorderLayout;

public class StoragePanel extends BasePanel {

    public StoragePanel() {
        super("Storage Management", "Owner: Shaimaa - 1D Array");
        content.add(todo("TODO: Storage rooms, shelves used / free, move artifacts between storage and halls"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
