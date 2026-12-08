package museum.ui;

import java.awt.BorderLayout;

public class TimeCapsulePanel extends BasePanel {

    public TimeCapsulePanel() {
        super("Time Capsule", "Owner: Menna - SinglyLinkedList of stories per artifact");
        content.add(todo("TODO: Choose an artifact, then add / edit / delete / browse its stories"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
