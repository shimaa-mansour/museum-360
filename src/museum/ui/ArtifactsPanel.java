package museum.ui;

import java.awt.BorderLayout;

public class ArtifactsPanel extends BasePanel {

    public ArtifactsPanel() {
        super("Artifact Management", "Owner: Menna - SinglyLinkedList");
        content.add(todo("TODO: Table of all artifacts + form (add / edit / delete) + search by name or ID"), BorderLayout.CENTER);
    }

    @Override
    public void refresh() {
        // TODO: reload data from MuseumData.get()
    }
}
